package com.centaline.hdc.service.service.baseInfo;

import com.centaline.hdc.entity.po.baseInfo.BusinessZonePo;
import com.centaline.hdc.entity.po.baseInfo.GscopePo;
import com.centaline.hdc.entity.po.baseInfo.MapPointsPo;
import com.centaline.hdc.service.dao.baseInfo.BusinessZoneDao;
import com.centaline.hdc.service.dao.baseInfo.GscopeDao;
import com.centaline.hdc.service.dao.baseInfo.MapPointsDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.awt.geom.Point2D;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 距离、区域等相关测算接口
 * */
@Service
public class GeometryService {

    @Autowired
    private MapPointsDao mapPointsDao;
    @Autowired
    private GscopeDao gscopeDao;
    @Autowired
    private BusinessZoneDao businessZoneDao;

    /**
     * 获取符合的板块
     */
    public GscopePo getGscopeByLatLong(BigDecimal longitudes, BigDecimal latitudes) {
        MapPointsPo mapPointsPo = new MapPointsPo();
        mapPointsPo.setLongitudes(longitudes);
        mapPointsPo.setLatitudes(latitudes);
        //获取距离最近的板块集合
        List<MapPointsPo> poList = mapPointsDao.getMapPointsDistanceForGscope(mapPointsPo);
        if (CollectionUtils.isEmpty(poList)) {
            return null;
        }
        //获取集合下所有板块围栏坐标
        List<Integer> ids = poList.stream().map(MapPointsPo::getGscopeID).distinct().collect(Collectors.toList());
        List<MapPointsPo> mapPointsPos = mapPointsDao.getMapPointsByGscopeId(ids);
        Integer gscopeId = 0;
        for (Integer id : ids) {
            List<MapPointsPo> tempPos = mapPointsPos.stream().filter(p -> p.getGscopeID().equals(id)).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(tempPos)) {
                if (contains(tempPos, longitudes.toString(), latitudes.toString())) {
                    gscopeId = id;
                    break;
                }
            }
        }
        GscopePo gscopePo = null;
        if (gscopeId > 0) {
            gscopePo = gscopeDao.getById(gscopeId);
        }
        return gscopePo;
    }


    /**
     * 获取符合的片区
     */
    public BusinessZonePo getBusinessZoneByLatLong(BigDecimal longitudes, BigDecimal latitudes) {
        MapPointsPo mapPointsPo = new MapPointsPo();
        mapPointsPo.setLongitudes(longitudes);
        mapPointsPo.setLatitudes(latitudes);
        //获取距离最近的板块集合
        List<MapPointsPo> poList = mapPointsDao.getMapPointsDistanceForZone(mapPointsPo);
        if (CollectionUtils.isEmpty(poList)) {
            return null;
        }
        //获取集合下所有板块围栏坐标
        List<Integer> ids = poList.stream().map(MapPointsPo::getZoneID).distinct().collect(Collectors.toList());
        List<MapPointsPo> mapPointsPos = mapPointsDao.getMapPointsByZoneId(ids);
        Integer zoneId = 0;
        for (Integer id : ids) {
            List<MapPointsPo> tempPos = mapPointsPos.stream().filter(p -> p.getZoneID().equals(id)).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(tempPos)) {
                if (true|| contains(tempPos, longitudes.toString(), latitudes.toString())) {
                    zoneId = id;
                    break;
                }
            }
        }
        BusinessZonePo businessZonePo = null;
        if (zoneId > 0) {
            businessZonePo = businessZoneDao.getById(zoneId);
        }
        return businessZonePo;
    }

    /**
     * 判断片区、街道是否在指定区域内
     *
     * @param poList    坐标集合
     * @param longitude 经度
     * @param latitude  纬度
     * @return true=在坐标集合内，false=不在坐标集合内
     */
    private boolean contains(List<MapPointsPo> poList, String longitude, String latitude) {

        double[] longitudePointArray = new double[poList.size()];
        double[] latitudePointArray = new double[poList.size()];
        for (int i = 0; i < poList.size(); i++) {
            longitudePointArray[i] = Double.parseDouble(poList.get(i).getLongitudes().toString());
            latitudePointArray[i] = Double.parseDouble(poList.get(i).getLatitudes().toString());
        }
        double pointLongitude = Double.parseDouble(longitude);
        double pointLatitude = Double.parseDouble(latitude);
        return isInPolygon(pointLatitude, pointLongitude, latitudePointArray, longitudePointArray);
    }


    /**
     * 判断是否在多边形区域内
     *
     * @param x      要判断的点的横坐标，纬度
     * @param y      要判断的点的纵坐标，经度
     * @param xArray 区域各顶点的横坐标数组，纬度
     * @param yArray 区域各顶点的纵坐标数组，经度
     * @return true=在多边形区域内，false=不在多边形区域内
     */
    public static boolean isInPolygon(double x, double y, double[] xArray, double[] yArray) {
        // 将要判断的横纵坐标组成一个点
        Point2D.Double point = new Point2D.Double(x, y);
        // 将区域各顶点的横纵坐标放到一个点集合里面
        List<Point2D.Double> pointList = new ArrayList<>();
        double polygonPointX = 0.0, polygonPointY = 0.0;
        for (int i = 0; i < xArray.length; i++) {
            // X表示纬度
            polygonPointX = xArray[i];
            // Y表示经度
            polygonPointY = yArray[i];
            Point2D.Double polygonPoint = new Point2D.Double(polygonPointX, polygonPointY);
            pointList.add(polygonPoint);
        }
        return check(point, pointList);
    }

    /**
     * 一个点是否在多边形内
     *
     * @param point   要判断的点的横纵坐标
     * @param polygon 组成的顶点坐标集合
     * @return true=在坐标集合内，false=不在坐标集合内
     */
    private static boolean check(Point2D.Double point, List<Point2D.Double> polygon) {
        java.awt.geom.GeneralPath generalPath = new java.awt.geom.GeneralPath();
        Point2D.Double first = polygon.get(0);
        // 通过移动到指定坐标（以双精度指定），将一个点添加到路径中
        generalPath.moveTo(first.x, first.y);
        polygon.remove(0);
        for (Point2D.Double d : polygon) {
            // 通过绘制一条从当前坐标到新指定坐标（以双精度指定）的直线，将一个点添加到路径中。
            generalPath.lineTo(d.x, d.y);
        }
        // 将几何多边形封闭
        generalPath.lineTo(first.x, first.y);
        generalPath.closePath();
        // 测试指定的 Point2D 是否在 Shape 的边界内。
        return generalPath.contains(point);
    }
}
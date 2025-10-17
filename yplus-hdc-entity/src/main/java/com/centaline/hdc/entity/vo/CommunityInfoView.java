package com.centaline.hdc.entity.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.centaline.hdc.entity.constants.JwtConstants;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Data
@NoArgsConstructor
public class CommunityInfoView {
    public CommunityInfoView(Integer _estateID, String _estateName, Integer _estateSchoolNum){
        estateName=_estateName;
        estateSchoolNum=_estateSchoolNum;
        estateID=_estateID;
    }

    /**
     * 楼盘id
     */
    private Integer estateID ;

    /**
     * 楼盘编码
     **/
    public String estateCode;

    /**
     * 产证名称
     **/
    public String certName;

    /**
     * 楼盘名称
     */
    private String estateName ;

    /**
     * 行政区
     */
    private String districtName;

    /**
     * 地理片区
     */
    private String businessZoneName;

    /**
     * 地址
     */
    private String detailAddress;

    /**
     * 物业用途
     */
    private String propertyUsage;

    /**
     * 栋座数
     */
    private Integer buildingNum ;


    /**
     * 房间数
     */
    private Integer roomNum ;

    /**
     * 是否锁定
     **/
    public String isLock;

    private Integer propertyNumber;


    private Integer imgNum;

    private String type;

    /**
     * 对口学校
     */
    private Integer estateSchoolNum;

    /**
     * 竣工年代
     */
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy" , timezone = "GMT+8")
    private Date completeYear ;

    /**
     * 楼盘数
     */
    private Integer estateNum;

    /**
     * 总户数
     */
    private Integer houseNum;

    public Integer districtID;

    public Integer businessDistrictID;

    public String businessDistrictName;

    /**
     * 创建日期(时间戳)
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_YMD_FORMAT)
    public Date createTime;

    /**
     * 更新日期(时间戳)
     **/
    @DateTimeFormat(pattern = JwtConstants.DATE_TIME_FORMAT)
    @JsonFormat(pattern = JwtConstants.DATE_YMD_FORMAT)
    private Date updateTime;


    /**
     * 更新用户名称
     **/
    private String updateUserName;

    private Integer houseTypeImgNum;
    /**
     * 板块名称
     **/
    public String gscopeName;

    public Integer gscopeID;

    public String cityName;


    /**
     * 写字楼战区
     **/
    public String officeDistrictName;
    /**
     * 写字楼片区
     **/
    public Integer officeZoneID;

    /**
     * 写字楼片区
     **/
    public String officeZoneName;

    /**
     * 工商铺战区
     **/
    public Integer shopDistrictID;

    /**
     * 工商铺战区
     **/
    public String shopDistrictName;
    /**
     * 工商铺片区
     **/
    public Integer shopZoneID;

    /**
     * 工商铺片区
     **/
    public String shopZoneName;

    public String marketLevel;

    public String parentEstateName;

    public Integer parentEstateID;
}

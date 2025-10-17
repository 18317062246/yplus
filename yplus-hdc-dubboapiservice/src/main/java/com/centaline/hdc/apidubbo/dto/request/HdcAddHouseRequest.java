package com.centaline.hdc.apidubbo.dto.request;

import com.esotericsoftware.kryo.DefaultSerializer;
import com.esotericsoftware.kryo.serializers.CompatibleFieldSerializer;
import lombok.Data;

import java.math.BigDecimal;

/**
 * A+������Դ��ʱ������¥���ֵ䷿��
 **/
@DefaultSerializer(CompatibleFieldSerializer.class)
@Data
public class HdcAddHouseRequest {
    private static final long serialVersionUID = 5573832826736049151L;
    /**
     * ����KeyId
     **/
    public String buildingKeyId;
    /**
     * ���� KeyId
     **/
    public String directionKeyId;


    /**
     * A+��Ӧhousekeyid
     **/
    public String aplusId;

    /**
     * ��������
     **/
    public Integer buildingType;

    /**
     * ������������
     **/
    public String buildingTypeName;

    /**
     * ���Ź��� ������ʽ
     **/
    public String houseRoomNoRule;

    /**
     * �Ƿ����ⷿ��
     **/
    public Boolean isSpecialRoomNo = false;

    /**
     * ���Ų�֤��
     **/
    public String houseRightName;

    /**
     * �����
     **/
    public String roomNo;

    /**
     * ��Ԫ����
     **/
    public String unitName;

    /**
     * ���ⷿ��
     **/
    public String specialRoomNo;


    /**
     * �Ƿ�һ��
     **/
    public Boolean isNewHouse = false;

    /**
     * �Ƿ�˫ƴ
     **/
    public Boolean isDuplexHouse = false;

    /**
     * ������;
     **/
    public Integer propertyUsage;

    /**
     * ����ͼid
     **/
    public Long houseTypeImgID;

    /**
     * ��̯���
     **/
    public BigDecimal shareArea;

    /**
     * �������
     **/
    public BigDecimal buildingArea;

    /**
     * ʵ�����
     **/
    public BigDecimal actualArea;

    /**
     * ���ͽṹ
     **/
    public Integer houseType;

    /**
     * ����¥��
     **/
    public Integer floor;

    /**
     * ��¥��
     **/
    public Integer totalFloor;

    /**
     * �����
     **/
    public String floorName;


    /**
     * ��
     **/
    public Integer roomNumber;

    /**
     * ��
     **/
    public Integer hallNumber;

    /**
     * ��
     **/
    public Integer toiletNumber;

    /**
     * ��̨
     **/
    public Integer balconyNumber;

    /**
     * ����
     **/
    public Integer kitchenNumber;

    /**
     * ¶̨
     **/
    public String terrace;

    /**
     * ��԰
     **/
    public String garden;

    /**
     * ��԰��
     **/
    public Integer gardenNumber;

    /**
     * ��λ
     **/
    public Integer parking;

    /**
     * ��λλ��
     **/
    public String parkingLocation;

    /**
     * ������Դ
     **/
    public String dataSource;

    /**
     * �Ƿ�����
     **/
    public Boolean isLock = false;
    /**
     * �Ƿ����վ
     **/
    public Boolean isRecycleBin = false;

    /**
     * �Ƿ���ɾ��
     **/
    public Boolean isDelete = false;

    /**
     * �Ƿ��������ͼ
     **/
    public Boolean isHouseTypeImgLinked = false;

    /**
     * �����û�
     **/
    public String createUserNo;

    /**
     * �����û�����
     **/
    public String createUserName;


    /**
     * �����û�
     **/
    public String updateUserNo;

    /**
     * �����û�����
     **/
    public String updateUserName;


    /**
     * �Ƿ������޸ķ���
     **/
    public Boolean isNotUpdateRoomNo = false;

    /**
     * ��ʼ¥��
     **/
    public Integer startFloor;

    /**
     * �Ƿ��ⷿ
     **/
    public Boolean isPublicHouse = false;
    /**
     * ��ֹ����
     */
    public Boolean noPublicSale;
    /**
     * ��ֹ����
     */
    public Boolean noPublicRent;
}
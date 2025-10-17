
/****** Object:  StoredProcedure [dbo].[SP_HDC_EDIT_EST_Estate]    Script Date: 2024/12/27 10:56:42 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO


CREATE PROC [dbo].[SP_HDC_EDIT_EST_Estate]
@OperationType VARCHAR(50)=NULL,    --ADD:新增  UPDATE:修改  DELETE：删除  TRASH:放入回收站  RESTORE:从回收站恢复
@EstateIDs dbo.TYPE_TABLE_intID READONLY,
@SchoolIDs dbo.TYPE_TABLE_intID READONLY,   --对应学校
@StationIDs dbo.TYPE_TABLE_intID READONLY, --对应地铁站点
@MappingEstateIds dbo.TYPE_TABLE_intID READONLY,   --关联楼盘
@EstatePropertyUsages dbo.TYPE_TABLE_intID READONLY, --物业类型[dbo].[EST_EstatePropertyUsage]
--@PeerCompanyEstates [dbo].[TYPE_TABLE_PeerCompanyEstate] READONLY,  --行家楼盘 20241226独立处理
@AddressIds dbo.TYPE_TABLE_intID READONLY,   --关联地址
@PropertyRightIds dbo.TYPE_TABLE_intID READONLY,   --产权性质
@CityID int=NULL,
@DistrictID int=NULL,
@GscopeID int=NULL,
@ZoneID INT=NULL,
@StreetID INT=NULL,
@EstateType int=NULL,
@EstateName nvarchar(50)=NULL,
@EstateNameFullPY varchar(100)=NULL,
@EstateNameFirstPY varchar(50)=NULL,
@EstateAlias nvarchar(500)=NULL,
@CertName nvarchar(50)=NULL,
@CertNameFullPY varchar(100)=NULL,
@CertNameFirstPY varchar(50)=NULL,
@PropertyRight int=NULL,
@ArchitectureType int=NULL,
@HeatingType int=0, --add by hhz 20171220
@ArchitecturalStructure int=0, --add by hhz 20171220
@DwellingType int=null,  --add by yujf 2017-11-13
@BuildingArea numeric(18, 2)=NULL,
@CertAddress nvarchar(200)=NULL,
@GeneralAddress nvarchar(200)=NULL,
@DetailAddress nvarchar(200)=NULL,
@Developer nvarchar(50)=NULL,
@DeveloperOther nvarchar(100)=NULL,
@PropertyCompany nvarchar(50)=NULL,
@PropertyCompanyTel VARCHAR(50)=NULL,  --add by yujf 2018-06-11 物业电话
@PropertyManagementFee numeric(18, 2)=NULL,
@AdvertisingDesign nvarchar(50)=NULL,
@DecorationSituation  int=0,
@DesignCompany nvarchar(50)=NULL,
@LandscapeCompany nvarchar(50)=NULL,
@ConstructionCompany nvarchar(50)=NULL,
@ParkingProportion nvarchar(50)=NULL,
@ParkingSpace nvarchar(50)=NULL,
@ParkingFee numeric(18, 2)=NULL,
@ParkingFeeDesc nvarchar(50)=NULL,
@LandNumber varchar(50)=NULL,
@GreeningRate numeric(18, 2)=NULL,
@FloorRate numeric(18, 2)=NULL,
@ContractNumber varchar(50)=NULL,
@HandoverDate date=NULL,
@OpeningDate date=NULL,
@LandUsage int=NULL,
@LandApproveDate date=NULL,
@CoverArea numeric(18, 2)=NULL,
@PropertyRightYears int=NULL,
@CompletedYear date=NULL,
@Longitudes float=NULL,
@Latitudes float=NULL,
@PlanHouseNumber INT=0, --add by yujf 2018-06-15
@BuildingNumber int=NULL,
@PropertyNumber int=NULL,
@AvgPrice numeric(18, 2)=NULL,
@MinAvgPrice numeric(18, 2)=NULL,
@MaxAvgPrice numeric(18, 2)=NULL,
@MinArea numeric(18, 2)=NULL,
@MaxArea numeric(18, 2)=NULL,
@MainArea numeric(18, 2)=NULL,
@MainTotalPrice numeric(18, 2)=NULL,
@ArchitecturalStyle nvarchar(50)=NULL,
@IsHouseTypeImgLock bit=NULL,
@IsDynamicEstate bit=NULL,
@ElevatorUnitNumber int=NULL,
@PreSaleLicense nvarchar(50)=NULL,
@RoomNoRule int=NULL,
@SaleAddress nvarchar(100)=NULL,
@SaleTEL varchar(50)=NULL,
@DataSource varchar(50)=NULL,
@MarketLevel tinyint=3,  --add by yujf 2018-06-04
@ShowInWeb bit=NULL,
@IsPublic bit=NULL,
@IsLock bit=NULL,
@PANO varchar(50)=NULL,
@EstateDESC nvarchar(max)=NULL,
@AroundDESC nvarchar(max)=NULL,
@AroundTraffic nvarchar(max)=NULL,
@AroundFacilitie nvarchar(max)=NULL,
@EstateFeature nvarchar(max)=NULL,
@PlanFacilitie nvarchar(max)=NULL,
@ShoppingDesc nvarchar(max)=NULL,
@BankDesc nvarchar(max)=NULL,
@CateringDesc nvarchar(max)=NULL,
@MetroDesc nvarchar(max)=NULL,
@HotelDesc nvarchar(max)=NULL,
@Infrastructure nvarchar(max)=NULL,
@UserName NVARCHAR(50)=NULL,
@UserNo VARCHAR(50)=NULL,
@SyncCCES BIT=NULL,
@SyncLianDong BIT=NULL,
@SyncFangYouQuan BIT=NULL,
@IsNewEstate BIT=0,
@ProxyBeginTime datetime=NULL,
@ProxyEndTime datetime=NULL,
@ElectricityType NVARCHAR(10)=NULL,
@WaterType NVARCHAR(10)=NULL,
@SaleCompany  NVARCHAR(100)=NULL,
@PropertyManagementFeeDesc NVARCHAR(100)=NULL,
@ParentEstateID  int=NULL,
@IsBigEstate bit=NULL,
@GasType NVARCHAR(10)=NULL,
@BusinessDistrictID  int=NULL,
@IsEstateImgLock  bit=NULL,
@IsOnlyRent  bit=NULL,
@EstateWebName NVARCHAR(100)=NULL,
@NoPublic bit=NULL,
@ElevatorNumber  NVARCHAR(50)=NULL,
@OfficeDistrictID  int=NULL,
@OfficeZoneID  int=NULL,
@ShopDistrictID  int=NULL,
@ShopZoneID  int=NULL,
@FloorHeightType int=NULL,
@DistrictType int=NULL,
@IsLuxurious  bit=NULL

AS
BEGIN
	IF @OperationType='ADD'  --新增
BEGIN
BEGIN TRAN

SET @CertNameFullPY=[dbo].[F_GetFullPY](@CertName)
		SET @CertNameFirstPY=[dbo].[F_GetPYSX](@CertName)
		SET @EstateNameFullPY=[dbo].[F_GetFullPY](@EstateName)
		SET @EstateNameFirstPY=[dbo].[F_GetPYSX](@EstateName)

			DECLARE @EstateID INT
			SET @EstateID=NEXT VALUE FOR dbo.Seq_EstateID

			INSERT INTO [dbo].[EST_Estate]
			(EstateID,CityID, DistrictID, GscopeID,ZoneID, EstateType, EstateName, EstateNameFullPY, EstateNameFirstPY,
			EstateAlias, CertName, CertNameFullPY, CertNameFirstPY, PropertyRight,
			ArchitectureType, HeatingType,ArchitecturalStructure,BuildingArea, CertAddress, GeneralAddress, DetailAddress, Developer, PropertyCompany,
			PropertyCompanyTel,
			PropertyManagementFee, AdvertisingDesign, DecorationSituation, DesignCompany, LandscapeCompany,
			ConstructionCompany, ParkingProportion, ParkingSpace, ParkingFee, LandNumber, GreeningRate, FloorRate,
			ContractNumber, HandoverDate, OpeningDate, LandUsage, LandApproveDate, CoverArea, PropertyRightYears,
			CompletedYear, Longitudes, Latitudes,
			PlanHouseNumber,
			BuildingNumber, PropertyNumber, AvgPrice, MinAvgPrice, MaxAvgPrice,
			MinArea, MaxArea, MainArea, MainTotalPrice, ArchitecturalStyle, IsHouseTypeImgLock, IsDynamicEstate,
			Elevator_UnitNumber, PreSaleLicense, RoomNoRule, SaleAddress, SaleTEL, DataSource,MarketLevel,ShowInWeb,IsPublic,IsLock,CreateUserNo,CreateUserName,CreateTime,UpdateUserNo,UpdateUserName, UpdateTime
			,[IsNewEstate],[ProxyBeginTime],[ProxyEndTime],ElectricityType,WaterType,
			SaleCompany,PropertyManagementFeeDesc,ParentEstateID,IsBigEstate,GasType,BusinessDistrictID,
			DwellingType,
			IsEstateImgLock,IsOnlyRent,EstateWebName,DeveloperOther,NoPublic,ElevatorNumber
			,[OfficeDistrictID] ,[OfficeZoneID],[ShopDistrictID],[ShopZoneID],FloorHeightType,DistrictType,ParkingFeeDesc,IsLuxurious,StreetID
			)
			VALUES
			(
			@EstateID,@CityID,@DistrictID,@GscopeID,@ZoneID,@EstateType,@EstateName,@EstateNameFullPY,@EstateNameFirstPY,@EstateAlias,
			@CertName,@CertNameFullPY,@CertNameFirstPY,@PropertyRight,@ArchitectureType,@HeatingType,@ArchitecturalStructure,
			@BuildingArea,@CertAddress,@GeneralAddress,@DetailAddress,@Developer,@PropertyCompany,
			@PropertyCompanyTel,
			@PropertyManagementFee,@AdvertisingDesign,@DecorationSituation,@DesignCompany,@LandscapeCompany,
			@ConstructionCompany,@ParkingProportion,@ParkingSpace,@ParkingFee,@LandNumber,@GreeningRate,@FloorRate,
			@ContractNumber,ISNULL(@HandoverDate,'1900-01-01'),ISNULL(@OpeningDate,'1900-01-01'),@LandUsage,
			ISNULL(@LandApproveDate,'1900-01-01'),@CoverArea,@PropertyRightYears,
			ISNULL(@CompletedYear,'1900-01-01'),@Longitudes,@Latitudes,
			@PlanHouseNumber,
			@BuildingNumber,@PropertyNumber,@AvgPrice,@MinAvgPrice,@MaxAvgPrice,
			@MinArea,@MaxArea,@MainArea,@MainTotalPrice,@ArchitecturalStyle,@IsHouseTypeImgLock,@IsDynamicEstate,
			@ElevatorUnitNumber,@PreSaleLicense,@RoomNoRule,@SaleAddress,@SaleTEL,@DataSource,@MarketLevel,ISNULL(@ShowInWeb,0),ISNULL(@IsPublic,0),ISNULL(@IsLock,0),@UserNo,@UserName,GETDATE(),@UserNo,@UserName,GETDATE()
			,@IsNewEstate,@ProxyBeginTime,@ProxyEndTime	,@ElectricityType,@WaterType,
			@SaleCompany,@PropertyManagementFeeDesc,@ParentEstateID,@IsBigEstate,@GasType,@BusinessDistrictID,
			@DwellingType,
			@IsEstateImgLock,@IsOnlyRent,@EstateWebName,@DeveloperOther,@NoPublic,@ElevatorNumber,
			@OfficeDistrictID,@OfficeZoneID,@ShopDistrictID ,@ShopZoneID,@FloorHeightType,@DistrictType ,@ParkingFeeDesc,@IsLuxurious,@StreetID
			)

			 --关联地址
			IF EXISTS(SELECT TOP 1 * FROM @AddressIds)
BEGIN
INSERT INTO [dbo].[ORM_EstateAddress]
([EstateID]
    ,[ParentEstateID]
    ,[AddressID]
    ,[IsDelete]
    ,[CreateTime]
    ,[UpdateTime])
SELECT @EstateID,0,ID,0,GETDATE(),GETDATE() FROM @AddressIds
END
			 --关联楼盘
			IF EXISTS(SELECT TOP 1 * FROM @MappingEstateIds)
BEGIN
UPDATE [dbo].[EST_Estate]
SET
    [ParentEstateID]=@EstateID,
    UpdateTime=GETDATE(),
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName
WHERE EstateID IN (
    SELECT ID FROM @MappingEstateIds
    )
--更新地址
UPDATE [dbo].[ORM_EstateAddress]
SET
    [ParentEstateID]=@EstateID,
    UpdateTime=GETDATE()
WHERE EstateID IN (
    SELECT ID FROM @MappingEstateIds
    )
END
INSERT INTO [dbo].[EST_Estate_AdditionInfo]
(EstateID, PANO, EstateDESC, AroundDESC, AroundTraffic, AroundFacilitie, EstateFeature, PlanFacilitie,ShoppingDesc,BankDesc,CateringDesc,MetroDesc,HotelDesc,Infrastructure)
VALUES
    (
    @EstateID, @PANO, @EstateDESC, @AroundDESC, @AroundTraffic, @AroundFacilitie, @EstateFeature, @PlanFacilitie,@ShoppingDesc,@BankDesc,@CateringDesc,@MetroDesc,@HotelDesc,@Infrastructure
    )

INSERT INTO [dbo].[ORM_EstateID]
(EstateID, EstateCode, APlusID, CreateTime, UpdateTime)
VALUES
    (
    @EstateID,
    dbo.F_Get36xCode('E'+LEFT(CONVERT(VARCHAR(50),@CityID),4),@EstateID,6),  --楼盘代码
    newid(), GETDATE(), GETDATE()
    )
    --对应学校

    IF EXISTS(SELECT TOP 1 * FROM @SchoolIDs)
BEGIN
INSERT INTO [dbo].[ORM_Estate_School](SchoolID, EstateID)
SELECT DISTINCT ID AS SchoolID,@EstateID FROM @SchoolIDs WHERE ID>0  --开发传进来会有0，这里做个判断 by yujf 2017-09-04
END

			--对应地铁站点
			IF EXISTS(SELECT TOP 1 * FROM @StationIDs)
BEGIN
INSERT INTO [dbo].[ORM_Estate_Station](StationID, EstateID)
SELECT DISTINCT ID AS StationID,@EstateID FROM @StationIDs WHERE ID>0 --开发传进来会有0，这里做个判断 by yujf 2017-09-04
END
			--行家楼盘 20241226独立处理
			--IF EXISTS(SELECT TOP 1 * FROM @PeerCompanyEstates)
			--BEGIN
			--	INSERT INTO [dbo].[ORM_EstateID_PeerCompanyEstate](EstateID, EnumItemID, PeerEstate)
			--	SELECT DISTINCT @EstateID, EnumItemID, PeerEstate FROM @PeerCompanyEstates
			--END
			--物业类型
			IF EXISTS(SELECT TOP 1 * FROM @EstatePropertyUsages)
BEGIN
INSERT INTO [dbo].[EST_EstatePropertyUsage](EstateID,PropertyUsage)
SELECT DISTINCT @EstateID,ID FROM @EstatePropertyUsages
END
			--产权性质
			IF EXISTS(SELECT TOP 1 * FROM @PropertyRightIds)
BEGIN
DELETE FROM [dbo].[EST_EstatePropertyRight]  WHERE EstateID=@EstateID
INSERT INTO [dbo].[EST_EstatePropertyRight](EstateID,PropertyRight)
SELECT DISTINCT @EstateID,ID FROM @PropertyRightIds
END


			--同步控制 add by yujf 2018-06-07
			IF @MarketLevel<>3
BEGIN
INSERT INTO [dbo].[CFG_DataSync](EstateID, CCES, LianDong, FangYouQuan)
VALUES(@EstateID,@SyncCCES,@SyncLianDong,@SyncFangYouQuan) --add by yujf 2018-06-07
END

SELECT @EstateID

    COMMIT TRAN

END


	IF @OperationType='UPDATE' AND (SELECT COUNT(*) FROM @EstateIDs)=1 --修改
BEGIN
BEGIN TRAN

SET @CertNameFullPY=[dbo].[F_GetFullPY](@CertName)
		SET @CertNameFirstPY=[dbo].[F_GetPYSX](@CertName)
		SET @EstateNameFullPY=[dbo].[F_GetFullPY](@EstateName)
		SET @EstateNameFirstPY=[dbo].[F_GetPYSX](@EstateName)
			--需要Update的EstateID
			DECLARE @UpdateEstateID INT =(SELECT TOP 1 ID FROM @EstateIDs)

			--add by yujf 2017 11-17 为应对拼音函数同音字问题增加
SELECT
        @EstateNameFullPY=CASE WHEN EstateName=@EstateName THEN EstateNameFullPY ELSE @EstateNameFullPY END,
        @EstateNameFirstPY=CASE WHEN EstateName=@EstateName THEN EstateNameFirstPY ELSE @EstateNameFirstPY END,
        @CertNameFullPY=CASE WHEN CertName=@CertName THEN CertNameFullPY ELSE @CertNameFullPY END,
        @CertNameFirstPY=CASE WHEN CertName=@CertName THEN CertNameFirstPY ELSE @CertNameFirstPY END
FROM [dbo].[EST_Estate] A
WHERE A.EstateID=@UpdateEstateID

    IF @HeatingType>0 AND (SELECT [HeatingType] FROM [dbo].[EST_Estate] WHERE EstateID=@UpdateEstateID)!=@HeatingType    --add by hhz 20171212  更新building表中的HeatingType
BEGIN
UPDATE B SET B.[HeatingType]=@HeatingType,B.UpdateTime=GETDATE()
    FROM [dbo].[EST_Estate] A
			INNER JOIN [dbo].[EST_Building] B
ON A.EstateID=B.EstateID
WHERE A.EstateID=@UpdateEstateID AND A.[HeatingType]=B.[HeatingType]
END


			IF @ArchitecturalStructure>0 AND (SELECT ArchitecturalStructure FROM [dbo].[EST_Estate] WHERE EstateID=@UpdateEstateID)!=@ArchitecturalStructure    --add by hhz 20171212  更新building表中的ArchitecturalStructure
			AND @MarketLevel=3 --add by yujf 2018-06-19
BEGIN
UPDATE B SET B.ArchitecturalStructure=@ArchitecturalStructure,B.UpdateTime=GETDATE()
    FROM [dbo].[EST_Estate] A
			INNER JOIN [dbo].[EST_Building] B
ON A.EstateID=B.EstateID
WHERE A.EstateID=@UpdateEstateID AND A.ArchitecturalStructure=B.ArchitecturalStructure
END

			--add by yujf 2018-06-19
			IF @PropertyManagementFee>0 AND (SELECT PropertyManagementFee FROM [dbo].[EST_Estate] WHERE EstateID=@UpdateEstateID)!=@PropertyManagementFee
BEGIN
UPDATE B SET B.PropertyManagementFee=@PropertyManagementFee,B.UpdateTime=GETDATE()
    FROM [dbo].[EST_Estate] A
			INNER JOIN [dbo].[EST_Building] B
ON A.EstateID=B.EstateID
WHERE A.EstateID=@UpdateEstateID AND A.PropertyManagementFee=B.PropertyManagementFee
END

			--add by yujf 2018-07-02
			IF @CompletedYear IS NOT NULL AND (SELECT CompletedYear FROM [dbo].[EST_Estate] WHERE EstateID=@UpdateEstateID)!=@CompletedYear
BEGIN
UPDATE B SET B.CompleteYear=@CompletedYear,B.UpdateTime=GETDATE()
    FROM [dbo].[EST_Estate] A
			INNER JOIN [dbo].[EST_Building] B
ON A.EstateID=B.EstateID
WHERE A.EstateID=@UpdateEstateID AND A.CompletedYear=B.CompleteYear
END

			--add by tongsl 2019-02-22
			IF @RoomNoRule >0 AND (SELECT RoomNoRule FROM [dbo].[EST_Estate] WHERE EstateID=@UpdateEstateID)!=@RoomNoRule
BEGIN
UPDATE B SET B.RoomNoRule=@RoomNoRule,B.UpdateTime=GETDATE()
    FROM [dbo].[EST_Estate] A
			INNER JOIN [dbo].[EST_Building] B
ON A.EstateID=B.EstateID
WHERE A.EstateID=@UpdateEstateID AND A.RoomNoRule=B.RoomNoRule
END

			--add by tongsl 2019-08-21
			IF @ElectricityType IS NOT NULL AND (SELECT ISNULL(ElectricityType,'') FROM [dbo].[EST_Estate] WHERE EstateID=@UpdateEstateID)!=@ElectricityType
BEGIN
UPDATE B SET B.ElectricityType=@ElectricityType,B.UpdateTime=GETDATE()
    FROM [dbo].[EST_Estate] A
			INNER JOIN [dbo].[EST_Building] B
ON A.EstateID=B.EstateID
WHERE A.EstateID=@UpdateEstateID AND ISNULL(A.ElectricityType,'')=ISNULL(B.ElectricityType,'')
END

			--add by tongsl 2019-08-21
			IF @WaterType IS NOT NULL AND (SELECT ISNULL(WaterType,'') FROM [dbo].[EST_Estate] WHERE EstateID=@UpdateEstateID)!=@WaterType
BEGIN
UPDATE B SET B.WaterType=@WaterType,B.UpdateTime=GETDATE()
    FROM [dbo].[EST_Estate] A
			INNER JOIN [dbo].[EST_Building] B
ON A.EstateID=B.EstateID
WHERE A.EstateID=@UpdateEstateID AND ISNULL(A.WaterType,'')=ISNULL(B.WaterType,'')
END


UPDATE A
SET
    CityID=@CityID,
    DistrictID=@DistrictID,
    GscopeID=@GscopeID,
    ZoneID=@ZoneID,
    EstateType=@EstateType,
    EstateName=@EstateName,
    EstateNameFullPY=@EstateNameFullPY,
    EstateNameFirstPY=@EstateNameFirstPY,
    EstateAlias=@EstateAlias,
    CertName=@CertName,
    CertNameFullPY=@CertNameFullPY,
    CertNameFirstPY=@CertNameFirstPY,
    PropertyRight=@PropertyRight,
    ArchitectureType=@ArchitectureType,
    HeatingType=@HeatingType, --add by hhz 20171220
    ArchitecturalStructure=@ArchitecturalStructure, --add by hhz 20171220
    BuildingArea=@BuildingArea,
    CertAddress=@CertAddress,
    GeneralAddress=@GeneralAddress,
    DetailAddress=@DetailAddress,
    Developer=@Developer,
    DeveloperOther=@DeveloperOther,
    PropertyCompany=@PropertyCompany,
    PropertyCompanyTel=@PropertyCompanyTel,
    PropertyManagementFee=@PropertyManagementFee,
    AdvertisingDesign=@AdvertisingDesign,
    DecorationSituation=@DecorationSituation,
    DesignCompany=@DesignCompany,
    LandscapeCompany=@LandscapeCompany,
    ConstructionCompany=@ConstructionCompany,
    ParkingProportion=@ParkingProportion,
    ParkingSpace=@ParkingSpace,
    ParkingFee=@ParkingFee,
    ParkingFeeDesc=@ParkingFeeDesc,
    LandNumber=@LandNumber,
    GreeningRate=@GreeningRate,
    FloorRate=@FloorRate,
    ContractNumber=@ContractNumber,
    HandoverDate=@HandoverDate,
    OpeningDate=@OpeningDate,
    LandUsage=@LandUsage,
    LandApproveDate=@LandApproveDate,
    CoverArea=@CoverArea,
    PropertyRightYears=@PropertyRightYears,
    CompletedYear=@CompletedYear,
    Longitudes=@Longitudes,
    Latitudes=@Latitudes,
    PlanHouseNumber=@PlanHouseNumber,
    BuildingNumber=@BuildingNumber,
    PropertyNumber=@PropertyNumber,
    AvgPrice=@AvgPrice,
    MinAvgPrice=@MinAvgPrice,
    MaxAvgPrice=@MaxAvgPrice,
    MinArea=@MinArea,
    MaxArea=@MaxArea,
    MainArea=@MainArea,
    MainTotalPrice=@MainTotalPrice,
    ArchitecturalStyle=@ArchitecturalStyle,
    IsHouseTypeImgLock=@IsHouseTypeImgLock,
    IsDynamicEstate=@IsDynamicEstate,
    Elevator_UnitNumber=@ElevatorUnitNumber,
    PreSaleLicense=@PreSaleLicense,
    RoomNoRule=@RoomNoRule,
    SaleAddress=@SaleAddress,
    SaleTEL=@SaleTEL,
    DataSource=@DataSource,
    MarketLevel=@MarketLevel,
    IsPublic=@IsPublic,
    ShowInWeb=@ShowInWeb,
    IsLock=ISNULL(@IsLock,0),
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName,
    UpdateTime=GETDATE(),
    [IsNewEstate]=@IsNewEstate,
    [ProxyBeginTime]=@ProxyBeginTime,
    [ProxyEndTime]=@ProxyEndTime,
    ElectricityType=@ElectricityType,
    WaterType=@WaterType,
    SaleCompany=@SaleCompany,
    PropertyManagementFeeDesc=@PropertyManagementFeeDesc,
    ParentEstateID=@ParentEstateID,
    IsBigEstate=@IsBigEstate,
    GasType=@GasType,
    BusinessDistrictID=@BusinessDistrictID,
    DwellingType=@DwellingType,
    IsEstateImgLock=@IsEstateImgLock,
    IsOnlyRent=@IsOnlyRent,
    EstateWebName=@EstateWebName,
    NoPublic=@NoPublic,
    ElevatorNumber=@ElevatorNumber,
    OfficeDistrictID=@OfficeDistrictID,
    OfficeZoneID=@OfficeZoneID,
    ShopDistrictID=@ShopDistrictID,
    ShopZoneID=@ShopZoneID,
    FloorHeightType=@FloorHeightType,
    DistrictType=@DistrictType,
    IsLuxurious=@IsLuxurious,
    StreetID=@StreetID

FROM [dbo].[EST_Estate] A
WHERE A.EstateID=@UpdateEstateID


    IF @PANO IS NOT NULL
BEGIN
UPDATE A SET A.[PANO]=@PANO
    FROM [dbo].[EST_Estate_AdditionInfo] A
WHERE A.EstateID=@UpdateEstateID
END

			IF @EstateDESC IS NOT NULL
BEGIN
UPDATE A SET A.EstateDESC=@EstateDESC
    FROM [dbo].[EST_Estate_AdditionInfo] A
WHERE A.EstateID=@UpdateEstateID
END

			IF @AroundDESC IS NOT NULL
BEGIN
UPDATE A SET A.AroundDESC=@AroundDESC
    FROM [dbo].[EST_Estate_AdditionInfo] A
WHERE A.EstateID=@UpdateEstateID
END

			IF @AroundTraffic IS NOT NULL
BEGIN
UPDATE A SET A.AroundTraffic=@AroundTraffic
    FROM [dbo].[EST_Estate_AdditionInfo] A
WHERE A.EstateID=@UpdateEstateID
END

			IF @AroundFacilitie IS NOT NULL
BEGIN
UPDATE A SET A.AroundFacilitie=@AroundFacilitie
    FROM [dbo].[EST_Estate_AdditionInfo] A
WHERE A.EstateID=@UpdateEstateID
END

			IF @EstateFeature IS NOT NULL
BEGIN
UPDATE A SET A.EstateFeature=@EstateFeature
    FROM [dbo].[EST_Estate_AdditionInfo] A
WHERE A.EstateID=@UpdateEstateID
END

			IF @PlanFacilitie IS NOT NULL
BEGIN
UPDATE A SET A.PlanFacilitie=@PlanFacilitie
    FROM [dbo].[EST_Estate_AdditionInfo] A
WHERE A.EstateID=@UpdateEstateID
END
			IF @ShoppingDesc IS NOT NULL
BEGIN
UPDATE A SET A.ShoppingDesc=@ShoppingDesc
    FROM [dbo].[EST_Estate_AdditionInfo] A
WHERE A.EstateID=@UpdateEstateID
END
			IF @BankDesc IS NOT NULL
BEGIN
UPDATE A SET A.BankDesc=@BankDesc
    FROM [dbo].[EST_Estate_AdditionInfo] A
WHERE A.EstateID=@UpdateEstateID
END
			IF @CateringDesc IS NOT NULL
BEGIN
UPDATE A SET A.CateringDesc=@CateringDesc
    FROM [dbo].[EST_Estate_AdditionInfo] A
WHERE A.EstateID=@UpdateEstateID
END
			IF @MetroDesc IS NOT NULL
BEGIN
UPDATE A SET A.MetroDesc=@MetroDesc
    FROM [dbo].[EST_Estate_AdditionInfo] A
WHERE A.EstateID=@UpdateEstateID
END
			IF @HotelDesc IS NOT NULL
BEGIN
UPDATE A SET A.HotelDesc=@HotelDesc
    FROM [dbo].[EST_Estate_AdditionInfo] A
WHERE A.EstateID=@UpdateEstateID
END
			IF @Infrastructure IS NOT NULL
BEGIN
UPDATE A SET A.Infrastructure=@Infrastructure
    FROM [dbo].[EST_Estate_AdditionInfo] A
WHERE A.EstateID=@UpdateEstateID
END

			 --关联地址
			IF EXISTS(SELECT TOP 1 * FROM @AddressIds)
BEGIN
			    --更新不在修改范围内的地址信息 标记删除
UPDATE [dbo].[ORM_EstateAddress] SET [IsDelete]=1 WHERE [EstateID]=@UpdateEstateID AND [AddressID] NOT IN(
    SELECT ID FROM @AddressIds
    )

INSERT INTO [dbo].[ORM_EstateAddress]
([EstateID]
    ,[ParentEstateID]
    ,[AddressID]
    ,[IsDelete]
    ,[CreateTime]
    ,[UpdateTime])
SELECT @UpdateEstateID,0,ID,0,GETDATE(),GETDATE() FROM @AddressIds WHERE ID
                                                                             NOT IN(
                                                                             SELECT [AddressID] FROM  [dbo].[ORM_EstateAddress] WHERE [EstateID]=@UpdateEstateID AND [IsDelete]=0
    )

--当子盘A从abc增加到abcde，则大盘地址变为abcdefz
DECLARE  @TempParentEstateID int
				SET @TempParentEstateID=(SELECT TOP 1 ParentEstateID FROM [dbo].[EST_Estate] WHERE [EstateID]=@UpdateEstateID)
				IF(@TempParentEstateID IS NOT NULL AND @TempParentEstateID>0 )
BEGIN
INSERT INTO [dbo].[ORM_EstateAddress]
([EstateID]
    ,[ParentEstateID]
    ,[AddressID]
    ,[IsDelete]
    ,[CreateTime]
    ,[UpdateTime])
SELECT @TempParentEstateID,0,ID,0,GETDATE(),GETDATE() FROM @AddressIds WHERE ID
                                                                                 NOT IN(
                                                                                 SELECT [AddressID] FROM  [dbo].[ORM_EstateAddress] WHERE [EstateID]=@TempParentEstateID AND [IsDelete]=0
    )

UPDATE [dbo].[ORM_EstateAddress]
SET
    [ParentEstateID]=@TempParentEstateID,
    UpdateTime=GETDATE()
WHERE EstateID=@UpdateEstateID
END
END

			--关联楼盘
			IF EXISTS(SELECT TOP 1 * FROM @MappingEstateIds)
BEGIN
UPDATE [dbo].[EST_Estate]
SET
    [ParentEstateID]=0 where [ParentEstateID]= @UpdateEstateID

UPDATE [dbo].[EST_Estate]
SET
    [ParentEstateID]=@UpdateEstateID,
    UpdateTime=GETDATE(),
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName
WHERE EstateID IN (
    SELECT ID FROM @MappingEstateIds
    )
END

			--产权性质
			IF EXISTS(SELECT TOP 1 * FROM @PropertyRightIds)
BEGIN
DELETE FROM [dbo].[EST_EstatePropertyRight]  WHERE EstateID=@UpdateEstateID
INSERT INTO [dbo].[EST_EstatePropertyRight](EstateID,PropertyRight)
SELECT DISTINCT @UpdateEstateID,ID FROM @PropertyRightIds
END
			--对应学校 学校没有更新不做处理


			IF (SELECT COUNT(*) FROM @SchoolIDs WHERE ID>0)>0
BEGIN
				DECLARE @Temp_BuildingSchoolID VARCHAR(2000)--临时变量
				DECLARE @Temp_EstateSchoolID VARCHAR(2000)
				DECLARE @Temp_EstateSchoolIDEach VARCHAR(2000),@split VARCHAR(1)
				SET @split = ','
				--查询小区下的学校ID
				SET @Temp_EstateSchoolID=ISNULL((STUFF((SELECT','+CONVERT(VARCHAR(20), Building_Estate.[SchoolID]) from  [dbo].[ORM_Estate_School] Building_Estate
											INNER JOIN [dbo].[EDU_School] School
											ON Building_Estate.[SchoolID]=School.SchoolID WHERE  School.IsDelete=0 AND Building_Estate.[EstateID]=@UpdateEstateID
											ORDER BY School.SchoolID
											FOR XML PATH('')),1,1,'')
											),'')

				--创建临时表变量存储需要更新的栋座ID
			    DECLARE @UpdateBuildingSchool_BuildingIds TABLE
				  (
					  BuildingID int
				  )
				INSERT @UpdateBuildingSchool_BuildingIds(BuildingID)
select BuildingID from (
                           SELECT   build.BuildingID
                                ,ISNULL(STUFF((
                               SELECT ',' +CONVERT(VARCHAR(20),sch.SchoolID)
                               FROM [dbo].[ORM_Building_School] sch
                               WHERE sch.BuildingID = build.BuildingID
                               ORDER BY sch.SchoolID
                               FOR XML PATH ( '' ) ), 1, 1, ''
					   ),'') EstSchool
                           FROM [dbo].[EST_Building] build
                           WHERE build.EstateID=@UpdateEstateID  AND  build.BuildingType!=128  AND build.IsDelete=0
                       )as A
where  (A.EstSchool=@Temp_EstateSchoolID OR A.EstSchool='')
       --栋座下无学校，与小区保持一致
       --清空栋座与学校一致的学校
    IF (SELECT COUNT(*) FROM @UpdateBuildingSchool_BuildingIds WHERE BuildingID>0)>0
BEGIN
DELETE FROM [dbo].[ORM_Building_School] WHERE BuildingID IN(
    SELECT BuildingID FROM @UpdateBuildingSchool_BuildingIds
    )
    --插入栋座与学校一致的学校（修改后）
INSERT INTO [dbo].[ORM_Building_School](SchoolID, BuildingID)
SELECT DISTINCT A.ID AS  SchoolID, B.BuildingID
FROM @SchoolIDs A,@UpdateBuildingSchool_BuildingIds B  WHERE A.ID>0
END
				 --更新屋苑学校
DELETE FROM [dbo].[ORM_Estate_School] WHERE  EstateID=@UpdateEstateID

INSERT INTO [dbo].[ORM_Estate_School](SchoolID, EstateID)
SELECT DISTINCT ID AS SchoolID,@UpdateEstateID FROM @SchoolIDs WHERE ID>0 --开发传进来会有0，这里做个判断 by yujf 2017-09-04
END

			IF (SELECT COUNT(*) FROM @SchoolIDs WHERE ID>0)>0
BEGIN
DELETE FROM [dbo].[ORM_Estate_School] WHERE  EstateID=@UpdateEstateID
INSERT INTO [dbo].[ORM_Estate_School](SchoolID, EstateID)
SELECT DISTINCT ID AS SchoolID,@UpdateEstateID FROM @SchoolIDs WHERE ID>0 --开发传进来会有0，这里做个判断 by yujf 2017-09-04
END


			--对应地铁站点
			IF EXISTS(SELECT TOP 1 * FROM @StationIDs)
BEGIN
DELETE FROM [dbo].[ORM_Estate_Station] WHERE  EstateID=@UpdateEstateID

INSERT INTO [dbo].[ORM_Estate_Station](StationID, EstateID)
SELECT DISTINCT ID AS StationID,@UpdateEstateID FROM @StationIDs WHERE ID>0 --开发传进来会有0，这里做个判断 by yujf 2017-09-04
END

			--物业类型
			IF EXISTS(SELECT TOP 1 * FROM @EstatePropertyUsages)
BEGIN
DELETE FROM [dbo].[EST_EstatePropertyUsage] WHERE  EstateID=@UpdateEstateID

INSERT INTO [dbo].[EST_EstatePropertyUsage](EstateID, PropertyUsage)
SELECT DISTINCT  @UpdateEstateID,ID FROM @EstatePropertyUsages WHERE ID>0 --开发传进来会有0，这里做个判断 by yujf 2017-09-04
END

			--广州楼盘修改端口名称，楼盘和栋座之前端口一致的也刷新
SELECT * INTO #OldPeerCompanyEstate FROM [dbo].[ORM_EstateID_PeerCompanyEstate] WHERE [EstateID]=@UpdateEstateID

--楼盘和栋座之前端口一致，现在要修改不一致的就行修改 20241226 楼盘对应端口 独立处理
--UPDATE B SET B.PeerEstate=D.PeerEstate
--FROM [dbo].[EST_Building] A
--INNER JOIN [dbo].[ORM_BuildingID_PeerCompanyEstate] B
--ON A.[BuildingID]=B.[BuildingID]
--INNER JOIN #OldPeerCompanyEstate C
--ON A.[EstateID]=C.[EstateID] AND B.EnumItemID=C.EnumItemID
--INNER JOIN (SELECT DISTINCT EnumItemID, PeerEstate FROM @PeerCompanyEstates) D
--ON B.EnumItemID=D.EnumItemID AND B.[PeerEstate]!=D.[PeerEstate]
--WHERE A.[EstateID]=@UpdateEstateID AND B.[PeerEstate]=C.[PeerEstate]

--楼盘和栋座之前端口一致，现在楼盘对应端口为空，栋座端口进行删除

--DELETE [dbo].[ORM_BuildingID_PeerCompanyEstate]
--FROM [dbo].[ORM_BuildingID_PeerCompanyEstate] B
--INNER JOIN [dbo].[EST_Building] A
--ON A.[BuildingID]=B.[BuildingID]
--INNER JOIN #OldPeerCompanyEstate C
--ON A.[EstateID]=C.[EstateID] AND B.EnumItemID=C.EnumItemID
--LEFT JOIN #PeerCompanyEstates D
--ON B.EnumItemID=D.EnumItemID AND B.[PeerEstate]!=D.[PeerEstate]
--WHERE A.[EstateID]=@UpdateEstateID AND B.[PeerEstate]=C.[PeerEstate] AND D.PeerEstate IS NULL



--行家楼盘 20241226 楼盘对应端口 独立处理
--IF EXISTS(SELECT TOP 1 * FROM @PeerCompanyEstates)
--BEGIN
--	DELETE FROM [dbo].[ORM_EstateID_PeerCompanyEstate] WHERE [EstateID]=@UpdateEstateID

--	INSERT INTO [dbo].[ORM_EstateID_PeerCompanyEstate](EstateID, EnumItemID, PeerEstate)
--	SELECT DISTINCT @UpdateEstateID,EnumItemID, PeerEstate FROM @PeerCompanyEstates
--END

--编辑楼盘【房源类型】从“一手盘”转为“二手盘”时，去掉该楼盘下房间全部一手房源标记 20230605
DECLARE  @DistrictTypeName VARCHAR(50)
			SET @DistrictTypeName=( select top 1 ItemName from  [dbo].[CFG_EnumItem] where  itemId=@DistrictType)
			IF(@DistrictTypeName='一手盘')
BEGIN
UPDATE  [dbo].[EST_House] SET IsNewHouse=1,UpdateTime=getdate() WHERE [EstateID]=@UpdateEstateID AND (IsNewHouse=0 or IsNewHouse is null)
END
			IF(@DistrictTypeName='二手盘')
BEGIN
UPDATE  [dbo].[EST_House] SET IsNewHouse=0,UpdateTime=getdate()  WHERE [EstateID]=@UpdateEstateID AND (IsNewHouse=1 or IsNewHouse is null)
END

			--add by yujf 2018-08-02 为了让CCES同步楼盘下面的Building和House时间一起改变，以便能增量同步过去
			--update by wangjc 20200817 新增LianDong和FangYouQuan
		    IF @SyncCCES=1
BEGIN
EXEC [dbo].[SP_HDC_EDIT_CCES_EST_UpdateTime] @UpdateEstateID,'CCES',@SyncCCES
END
ELSE IF @SyncLianDong=1
BEGIN
EXEC [dbo].[SP_HDC_EDIT_CCES_EST_UpdateTime] @UpdateEstateID,'LianDong',@SyncCCES
END
ELSE IF @SyncFangYouQuan=1
BEGIN
EXEC [dbo].[SP_HDC_EDIT_CCES_EST_UpdateTime] @UpdateEstateID,'FangYouQuan',@SyncCCES
END

			--同步表更新 add by yujf 2018-06-07
			--update by wangjc 20200817 此逻辑放到最后面
UPDATE [dbo].[CFG_DataSync]
SET CCES=@SyncCCES,LianDong=@SyncLianDong,FangYouQuan=@SyncFangYouQuan
WHERE [EstateID]=@UpdateEstateID

    COMMIT TRAN

END

	IF @OperationType='DELETE' AND (SELECT COUNT(*) FROM @EstateIDs)>0 --删除
BEGIN
BEGIN TRAN
UPDATE A
SET
    [IsDelete]=1,
    UpdateTime=GETDATE(),
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName
FROM
    [dbo].[EST_Estate] A
    JOIN @EstateIDs B
ON A.EstateID=B.ID

    COMMIT TRAN
END

	IF @OperationType='TRASH' AND (SELECT COUNT(*) FROM @EstateIDs)>0 --回收站
BEGIN
BEGIN TRAN
UPDATE A
SET
    IsRecycleBin=1,
    UpdateTime=GETDATE(),
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName
    FROM
			[dbo].[EST_Estate] A
			JOIN @EstateIDs B
ON A.EstateID=B.ID

    COMMIT TRAN
END


	IF @OperationType='RESTORE' AND (SELECT COUNT(*) FROM @EstateIDs)>0 --恢复
BEGIN
BEGIN TRAN
UPDATE A
SET
    [IsDelete]=0,
    IsRecycleBin=0,
    UpdateTime=GETDATE(),
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName
FROM
    [dbo].[EST_Estate] A
    JOIN @EstateIDs B
ON A.EstateID=B.ID

    COMMIT TRAN
END

END
GO


/****** Object:  StoredProcedure [dbo].[SP_HDC_EDIT_EST_PeerCompanyEstate]    Script Date: 2024/12/27 10:58:57 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE PROC [dbo].[SP_HDC_EDIT_EST_PeerCompanyEstate]
@OperationType VARCHAR(50)=NULL,    --ADD:新增  UPDATE:修改  DELETE：删除  TRASH:放入回收站  RESTORE:从回收站恢复
@EstateID  int=NULL,
@PeerCompanyEstates [dbo].[TYPE_TABLE_PeerCompanyEstate] READONLY  --行家楼盘
AS
BEGIN
	IF @OperationType='UPDATE'
BEGIN
BEGIN TRAN
		   --楼盘和栋座之前端口一致，现在要修改不一致的就行修改 20241226 楼盘对应端口 独立处理
			--UPDATE B SET B.PeerEstate=D.PeerEstate
			--FROM [dbo].[EST_Building] A
			--INNER JOIN [dbo].[ORM_BuildingID_PeerCompanyEstate] B
			--ON A.[BuildingID]=B.[BuildingID]
			--INNER JOIN #OldPeerCompanyEstate C
			--ON A.[EstateID]=C.[EstateID] AND B.EnumItemID=C.EnumItemID
			--INNER JOIN (SELECT DISTINCT EnumItemID, PeerEstate FROM @PeerCompanyEstates) D
			--ON B.EnumItemID=D.EnumItemID AND B.[PeerEstate]!=D.[PeerEstate]
			--WHERE A.[EstateID]=@UpdateEstateID AND B.[PeerEstate]=C.[PeerEstate]

			--楼盘和栋座之前端口一致，现在楼盘对应端口为空，栋座端口进行删除

			--DELETE [dbo].[ORM_BuildingID_PeerCompanyEstate]
			--FROM [dbo].[ORM_BuildingID_PeerCompanyEstate] B
			--INNER JOIN [dbo].[EST_Building] A
			--ON A.[BuildingID]=B.[BuildingID]
			--INNER JOIN #OldPeerCompanyEstate C
			--ON A.[EstateID]=C.[EstateID] AND B.EnumItemID=C.EnumItemID
			--LEFT JOIN #PeerCompanyEstates D
			--ON B.EnumItemID=D.EnumItemID AND B.[PeerEstate]!=D.[PeerEstate]
			--WHERE A.[EstateID]=@UpdateEstateID AND B.[PeerEstate]=C.[PeerEstate] AND D.PeerEstate IS NULL



			--行家楼盘 20241226 楼盘对应端口 独立处理
IF EXISTS(SELECT TOP 1 * FROM @PeerCompanyEstates)
BEGIN
DELETE FROM [dbo].[ORM_EstateID_PeerCompanyEstate] WHERE [EstateID]=@EstateID

INSERT INTO [dbo].[ORM_EstateID_PeerCompanyEstate](EstateID, EnumItemID, PeerEstate)
SELECT DISTINCT @EstateID,EnumItemID, PeerEstate FROM @PeerCompanyEstates
END
COMMIT TRAN

END
END
GO





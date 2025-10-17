
GO

/****** Object:  StoredProcedure [dbo].[SP_HDC_EDIT_EST_Building]    Script Date: 2023/10/17 16:05:50 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO












ALTER PROC [dbo].[SP_HDC_EDIT_EST_Building]
@OperationType VARCHAR(50)=NULL,    --ADD:新增  UPDATE:修改  DELETE：删除  TRASH:放入回收站  RESTORE:从回收站恢复
@BuildingIDs dbo.TYPE_TABLE_intID READONLY,
@EstateID [int]= NULL,
@BuildingName nvarchar(50) =NULL,
@CertName nvarchar(50) =NULL,
@BuildingType int =NULL,
@FloorHeightType int =NULL,
@ArchitectureType int =NULL,
@UnitNumber int =NULL,
@RoomNumber int =NULL,
@ElevatorNumber int =NULL,
@ElevatorRoomNumber int =NULL,
@TotalFloors int =NULL,
@PropertyManagementFee numeric(18, 2) =NULL,
@Longitudes float =NULL,
@Latitudes float =NULL,
@CompleteYear date =NULL,
@OwnHouseType nvarchar(100) =NULL,
@StairType int =NULL,
@StartFloor int =NULL,
@ArchitecturalStructure int =0,  --modify by hhz 20171220
@HeatingType int=0, --add by hhz 20171220
@DataSource varchar(50) =NULL,
@Sequence INT=NULL,
@BasementFloor INT=0, --add by yujf 2018-06-04
@DenyAdd bit =NULL,
@DenyUpdate bit =NULL,
@DenyDelete bit =NULL,
@IsInheritUpdate bit =NULL,
@UserName NVARCHAR(50)=NULL,
@UserNo VARCHAR(50)=NULL,
@BatchInsert_BuildingNamePrefix NVARCHAR(50)=NULL,   --批量新增栋座名前缀
@BatchInsert_BuildingNamePostfix NVARCHAR(50)=NULL,  --批量新增栋座名后缀
@BatchInsert_BuildingNoFrom INT=NULL,				 --批量新增栋座号起始
@BatchInsert_BuildingNoTO INT=NULL,                   --批量新增栋座号结束
@RoomNoRule int=NULL,
@PropertyRightYears int=NULL,
@ElectricityType NVARCHAR(10)=NULL,
@WaterType NVARCHAR(10)=NULL,
@IsPublicHouse bit=0,
@BuildingNameFullPY nvarchar=NULL,
@BuildingArea int=NULL,
@DenyUpdateFloor bit=NULL,
@BuildingNameFirstPY varchar(50)=NULL,
@CertNameFirstPY varchar(50)=NULL,
@PropertyManagementFeeDesc nvarchar(100)=NULL,
@PeerCompanyEstates [dbo].[TYPE_TABLE_PeerCompanyEstate] READONLY  ,  --行家楼盘
@BuildingPropertyUsages [dbo].TYPE_TABLE_intID READONLY  ,  --物业类型
@SchoolIDs dbo.TYPE_TABLE_intID READONLY, --对应学校
@NoPublicSale  bit=NULL,
@NoPublicRent  bit=NULL,
@Address nvarchar(500) =NULL

AS
BEGIN

	DECLARE @CityID INT=(SELECT CityID FROM [dbo].[EST_Estate] WHERE EstateID=@EstateID)

	IF @CompleteYear='1970'
BEGIN
	 SET @CompleteYear=(SELECT  [CompletedYear] FROM [dbo].[EST_Estate] WHERE EstateID=@EstateID)
END

	--批量新增栋座
	IF @OperationType='BATCHADD' AND @EstateID IS NOT NULL AND @BatchInsert_BuildingNoFrom IS NOT NULL
	   AND @BatchInsert_BuildingNoTO IS NOT NULL  --批量新增
BEGIN
BEGIN TRAN

CREATE TABLE #BuildingIDs(BuildingID BIGINT)	--需要返回BuildingID
CREATE TABLE #Buildings(EstateID INT,BuildingName NVARCHAR(50)) --生成的Building

--循环生成房间号
    WHILE @BatchInsert_BuildingNoFrom<=@BatchInsert_BuildingNoTO
BEGIN

INSERT INTO #Buildings VALUES
(@EstateID,
 ISNULL(@BatchInsert_BuildingNamePrefix,'')
     +CONVERT(VARCHAR(50),@BatchInsert_BuildingNoFrom)
     +ISNULL(@BatchInsert_BuildingNamePostfix,'')
)

    SET @BatchInsert_BuildingNoFrom=@BatchInsert_BuildingNoFrom+1  --递增

END

		IF NOT EXISTS(SELECT TOP 1 * FROM [dbo].[EST_Building] A JOIN #Buildings B
					  ON A.BuildingName=B.BuildingName AND A.EstateId=B.EstateId WHERE A.IsDelete=0) --不存在重复房号
BEGIN

			DECLARE @BatchBuildingID BIGINT --插入Building表返回的自增数字

			DECLARE @I INT=1 --循环起始值

			WHILE @I<=(SELECT COUNT(*) FROM #Buildings)  --开始循环插入Buildings表
BEGIN

				--得到BuildingID
				SET @BatchBuildingID=NEXT VALUE FOR dbo.Seq_BuildingID

				INSERT INTO [dbo].[EST_Building]
				(
				BuildingID,
				EstateID, BuildingName,
				IsInheritUpdate,
				BuildingType,
				ElevatorNumber,ElevatorRoomNumber,
				TotalFloors,  StairType, StartFloor, ArchitecturalStructure,HeatingType,BasementFloor,
				PropertyManagementFee,ArchitectureType, --add bu yujf 2018-06-06
				[CompleteYear], --add bu yujf 2018-07-02
				CreateUserNo, CreateUserName, CreateTime, UpdateUserNo, UpdateUserName, UpdateTime	,[RoomNoRule],PropertyRightYears,ElectricityType,WaterType,IsPublicHouse,BuildingNameFullPY,BuildingArea,DenyUpdateFloor,
				BuildingNameFirstPY,CertNameFirstPY,PropertyManagementFeeDesc,NoPublicSale,NoPublicRent


				)
SELECT
    @BatchBuildingID,
    @EstateID, BuildingName,
    @IsInheritUpdate,
    @BuildingType,
    @ElevatorNumber,@ElevatorRoomNumber,
    @TotalFloors,  @StairType, @StartFloor, @ArchitecturalStructure,@HeatingType,@BasementFloor,
    @PropertyManagementFee,@ArchitectureType, --add bu yujf 2018-06-06
    @CompleteYear,
    @UserNo, @UserName, GETDATE(), @UserNo, @UserName, GETDATE(),@RoomNoRule,@PropertyRightYears,@ElectricityType,@WaterType,@IsPublicHouse,[dbo].[F_GetFullPY](@BuildingName),@BuildingArea,@DenyUpdateFloor,
    [dbo].[F_GetPYSX](@BuildingName),[dbo].[F_GetPYSX](@CertName),@PropertyManagementFeeDesc,@NoPublicSale,@NoPublicRent
FROM
    (SELECT *,ROW_NUMBER() OVER(ORDER BY BuildingName) AS Num FROM #Buildings) A
WHERE Num=@I

INSERT INTO [dbo].[EST_BuildingUplinkInfo]
(BuildingID,[Address])
SELECT
    @BatchBuildingID,@Address

    --生成ORM Code
    INSERT INTO [dbo].[ORM_BuildingID]
(BuildingID, BuildingCode, APlusID, CreateTime, UpdateTime)
VALUES
    (@BatchBuildingID,
    dbo.F_Get36xCode('B'+LEFT(CONVERT(VARCHAR(50),@CityID),4),@BatchBuildingID,6),  --栋座代码
    NEWID(), GETDATE(), GETDATE())

    --对应学校
    IF EXISTS(SELECT TOP 1 * FROM @SchoolIDs)
BEGIN
INSERT INTO [dbo].[ORM_Building_School](SchoolID, BuildingID)
SELECT DISTINCT ID AS SchoolID,@BatchBuildingID FROM @SchoolIDs WHERE ID>0  --开发传进来会有0，这里做个判断
END

				--将BuildingID插入临时表
INSERT INTO #BuildingIDs
SELECT @BatchBuildingID

    exec [dbo].[SP_HDC_BATCHADD_BuildingFloor] @BuildingID=@BatchBuildingID
				--循环+1
SET @I=@I+1
END
END

		--广州批量新增栋座的时候，栋座对应端口默认取楼盘对应的端口
INSERT INTO [dbo].[ORM_BuildingID_PeerCompanyEstate](BuildingID, EnumItemID, PeerEstate)
SELECT C.[BuildingID],A.EnumItemID,A.PeerEstate
FROM [dbo].[ORM_EstateID_PeerCompanyEstate] A
    INNER JOIN [dbo].[EST_Building] B
ON A.[EstateID]=B.[EstateID]
    INNER JOIN #BuildingIDs C
    ON B.[BuildingID]=C.[BuildingID]
WHERE A.[EstateID]=@EstateID
GROUP BY C.[BuildingID],A.EnumItemID,A.PeerEstate

--返回BuildingID
SELECT * FROM #BuildingIDs

    COMMIT TRAN
END




	IF @OperationType='ADD'  --新增
BEGIN
BEGIN TRAN
SET @BuildingNameFullPY=[dbo].[F_GetFullPY](@BuildingName)
			SET @BuildingNameFirstPY=[dbo].[F_GetPYSX](@BuildingName)
			SET @CertNameFirstPY=[dbo].[F_GetPYSX](@CertName)
			DECLARE @BuildingID BIGINT
			SET @BuildingID=NEXT VALUE FOR dbo.Seq_BuildingID

			INSERT INTO [dbo].[EST_Building]
			(
			BuildingID,
			EstateID, BuildingName, CertName, BuildingType, FloorHeightType,
			ArchitectureType, UnitNumber, RoomNumber, ElevatorNumber, ElevatorRoomNumber,TotalFloors, PropertyManagementFee,
			Longitudes, Latitudes, CompleteYear,  OwnHouseType, StairType, StartFloor,
			ArchitecturalStructure, HeatingType,DataSource, Sequence,BasementFloor,DenyAdd, DenyUpdate, DenyDelete, IsInheritUpdate, IsRecycleBin,
			IsDelete, CreateUserNo, CreateUserName, CreateTime, UpdateUserNo, UpdateUserName, UpdateTime,RoomNoRule,PropertyRightYears,ElectricityType,WaterType,IsPublicHouse,BuildingNameFullPY,BuildingArea,DenyUpdateFloor,
			BuildingNameFirstPY,CertNameFirstPY,PropertyManagementFeeDesc,NoPublicSale,NoPublicRent
			)
			VALUES
			(
			@BuildingID,
			@EstateID,@BuildingName,@CertName,@BuildingType,@FloorHeightType,
			@ArchitectureType,@UnitNumber,@RoomNumber,@ElevatorNumber,@ElevatorRoomNumber,@TotalFloors,@PropertyManagementFee,
			@Longitudes,@Latitudes,@CompleteYear,@OwnHouseType,@StairType,@StartFloor,
			@ArchitecturalStructure,@HeatingType,@DataSource,@Sequence,@BasementFloor,@DenyAdd,@DenyUpdate,@DenyDelete,@IsInheritUpdate,
			0,0,@UserNo,@UserName,GETDATE(),@UserNo,@UserName,GETDATE()	,@RoomNoRule,@PropertyRightYears,@ElectricityType,@WaterType,@IsPublicHouse	,@BuildingNameFullPY,@BuildingArea,@DenyUpdateFloor	,
			@BuildingNameFirstPY,@CertNameFirstPY,@PropertyManagementFeeDesc,@NoPublicSale,@NoPublicRent
			)

			--行家楼盘
			IF EXISTS(SELECT TOP 1 * FROM @PeerCompanyEstates)
BEGIN
INSERT INTO [dbo].[ORM_BuildingID_PeerCompanyEstate](BuildingID, EnumItemID, PeerEstate)
SELECT DISTINCT @BuildingID, EnumItemID, PeerEstate FROM @PeerCompanyEstates
END
			--物业用途
			IF EXISTS(SELECT TOP 1 * FROM @BuildingPropertyUsages)
BEGIN
INSERT INTO [dbo].[EST_BuildingPropertyUsage](BuildingID, PropertyUsage)
SELECT DISTINCT @BuildingID,ID FROM @BuildingPropertyUsages
END


			--对应学校
			IF EXISTS(SELECT TOP 1 * FROM @SchoolIDs)
BEGIN
INSERT INTO [dbo].[ORM_Building_School](SchoolID, BuildingID)
SELECT DISTINCT ID AS SchoolID,@BuildingID FROM @SchoolIDs WHERE ID>0  --开发传进来会有0，这里做个判断
END

			--生成ORM Code
INSERT INTO [dbo].[ORM_BuildingID]
(BuildingID, BuildingCode, APlusID, CreateTime, UpdateTime)
VALUES
    (@BuildingID,
    dbo.F_Get36xCode('B'+LEFT(CONVERT(VARCHAR(50),@CityID),4),@BuildingID,6),  --栋座代码
    NEWID(), GETDATE(), GETDATE())

SELECT @BuildingID

    COMMIT TRAN

END


	IF @OperationType='UPDATE' AND (SELECT COUNT(*) FROM @BuildingIDs)=1 --修改
BEGIN
BEGIN TRAN

		DECLARE @UpdateBuildingID INT=(SELECT TOP 1 ID FROM @BuildingIDs)


			--add by tongsl 2019-08-21
			IF @ElectricityType IS NOT NULL AND (SELECT ISNULL(ElectricityType,'') FROM [dbo].[EST_Building] WHERE BuildingID=@UpdateBuildingID)!=@ElectricityType
BEGIN
UPDATE B SET B.ElectricityType=@ElectricityType,B.UpdateTime=GETDATE()
    FROM [dbo].[EST_Building] A
			INNER JOIN [dbo].[EST_BuildingFloor] B
ON A.BuildingID=B.BuildingID
WHERE A.BuildingID=@UpdateBuildingID AND ISNULL(A.ElectricityType,'')=ISNULL(B.ElectricityType,'')
END

			--add by tongsl 2019-08-21
			IF @WaterType IS NOT NULL AND (SELECT ISNULL(WaterType,'') FROM [dbo].[EST_Building] WHERE BuildingID=@UpdateBuildingID)!=@WaterType
BEGIN
UPDATE B SET B.WaterType=@WaterType,B.UpdateTime=GETDATE()
    FROM [dbo].[EST_Building] A
			INNER JOIN [dbo].[EST_BuildingFloor] B
ON A.BuildingID=B.BuildingID
WHERE A.BuildingID=@UpdateBuildingID AND ISNULL(A.WaterType,'')=ISNULL(B.WaterType,'')
END
			--下发禁止租盘
			IF @NoPublicRent IS NOT NULL AND (SELECT ISNULL(NoPublicSale,0) FROM [dbo].[EST_Building] WHERE BuildingID=@UpdateBuildingID)!=@NoPublicRent
BEGIN
UPDATE B SET B.NoPublicRent=@NoPublicRent,B.UpdateTime=GETDATE()
    FROM [dbo].[EST_Building] A
			INNER JOIN [dbo].[EST_House] B
ON A.BuildingID=B.BuildingID
WHERE A.BuildingID=@UpdateBuildingID AND ISNULL(A.NoPublicRent,0)=ISNULL(B.NoPublicRent,0)
END

			--下发禁止售盘
			IF @NoPublicSale IS NOT NULL AND (SELECT ISNULL(NoPublicSale,0) FROM [dbo].[EST_Building] WHERE BuildingID=@UpdateBuildingID)!=@NoPublicSale
BEGIN
UPDATE B SET B.NoPublicSale=@NoPublicSale,B.UpdateTime=GETDATE()
    FROM [dbo].[EST_Building] A
			INNER JOIN [dbo].[EST_House] B
ON A.BuildingID=B.BuildingID
WHERE A.BuildingID=@UpdateBuildingID AND ISNULL(A.NoPublicSale,0)=ISNULL(B.NoPublicSale,0)
END


			SET @BuildingNameFullPY=[dbo].[F_GetFullPY](@BuildingName)
			SET @BuildingNameFirstPY=[dbo].[F_GetPYSX](@BuildingName)
			SET @CertNameFirstPY=[dbo].[F_GetPYSX](@CertName)
UPDATE A
SET
    BuildingName=@BuildingName,
    CertName=@CertName,
    BuildingType=@BuildingType,
    FloorHeightType=@FloorHeightType,
    ArchitectureType=@ArchitectureType,
    UnitNumber=@UnitNumber,
    --RoomNumber=@RoomNumber,
    ElevatorNumber=@ElevatorNumber,
    ElevatorRoomNumber=@ElevatorRoomNumber,
    TotalFloors=@TotalFloors,
    PropertyManagementFee=@PropertyManagementFee,
    Longitudes=@Longitudes,
    Latitudes=@Latitudes,
    CompleteYear=@CompleteYear,
    OwnHouseType=@OwnHouseType,
    StairType=@StairType,
    StartFloor=@StartFloor,
    ArchitecturalStructure=@ArchitecturalStructure,
    HeatingType=@HeatingType, --add by hhz 20171220
    DataSource=@DataSource,
    Sequence=@Sequence,
    BasementFloor=@BasementFloor,
    DenyAdd=@DenyAdd,
    DenyUpdate=@DenyUpdate,
    DenyDelete=@DenyDelete,
    IsInheritUpdate=@IsInheritUpdate,
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName,
    UpdateTime=GETDATE(),
    RoomNoRule=@RoomNoRule,
    PropertyRightYears=@PropertyRightYears,
    ElectricityType=@ElectricityType,
    WaterType=@WaterType,
    IsPublicHouse=@IsPublicHouse,
    BuildingNameFullPY=@BuildingNameFullPY,
    BuildingArea=@BuildingArea,
    DenyUpdateFloor=@DenyUpdateFloor,
    BuildingNameFirstPY=@BuildingNameFirstPY,
    CertNameFirstPY=@CertNameFirstPY,
    PropertyManagementFeeDesc=@PropertyManagementFeeDesc,
    NoPublicSale=@NoPublicSale,
    NoPublicRent=@NoPublicRent
    FROM [dbo].[EST_Building] A
			JOIN @BuildingIDs B ON A.BuildingID=B.ID

--行家楼盘
DELETE FROM [dbo].[ORM_BuildingID_PeerCompanyEstate] WHERE BuildingID =@UpdateBuildingID

INSERT INTO [dbo].[ORM_BuildingID_PeerCompanyEstate](BuildingID, EnumItemID, PeerEstate)
SELECT DISTINCT @UpdateBuildingID,EnumItemID, PeerEstate FROM @PeerCompanyEstates

DELETE FROM [dbo].[EST_BuildingPropertyUsage] WHERE BuildingID =@UpdateBuildingID

    --物业用途
    IF EXISTS(SELECT TOP 1 * FROM @BuildingPropertyUsages)
BEGIN
INSERT INTO [dbo].[EST_BuildingPropertyUsage](BuildingID, PropertyUsage)
SELECT DISTINCT @UpdateBuildingID,ID FROM @BuildingPropertyUsages
END

			--对应学校
DELETE FROM [dbo].[ORM_Building_School] WHERE  BuildingID=@UpdateBuildingID

INSERT INTO [dbo].[ORM_Building_School](SchoolID, BuildingID)
SELECT DISTINCT ID AS SchoolID,@UpdateBuildingID FROM @SchoolIDs WHERE ID>0 --开发传进来会有0，这里做个判断

    COMMIT TRAN

END

	IF @OperationType='DELETE' AND (SELECT COUNT(*) FROM @BuildingIDs)>0 --删除
BEGIN
BEGIN TRAN
UPDATE A
SET
    [IsDelete]=1,
    UpdateTime=GETDATE(),
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName
FROM
    [dbo].[EST_Building] A
    JOIN @BuildingIDs B
ON A.BuildingID=B.ID

    COMMIT TRAN
END

	IF @OperationType='TRASH' AND (SELECT COUNT(*) FROM @BuildingIDs)>0 --回收站
BEGIN
BEGIN TRAN
UPDATE A
SET
    IsRecycleBin=1,
    UpdateTime=GETDATE(),
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName
    FROM
			[dbo].[EST_Building] A
			JOIN @BuildingIDs B
ON A.BuildingID=B.ID

    COMMIT TRAN
END


	IF @OperationType='RESTORE' AND (SELECT COUNT(*) FROM @BuildingIDs)>0 --恢复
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
    [dbo].[EST_Building] A
    JOIN @BuildingIDs B
ON A.BuildingID=B.ID

    COMMIT TRAN
END

END
























































GO



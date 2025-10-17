
GO

/****** Object:  StoredProcedure [dbo].[SP_HDC_EDIT_EST_House]    Script Date: 2023/10/17 16:26:58 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO








ALTER PROC [dbo].[SP_HDC_EDIT_EST_House]
@OperationType VARCHAR(50)=NULL,    --ADD:新增;BATCHADD:批量新增;UPDATE:修改;DELETE：删除;TRASH:放入回收站;RESTORE:从回收站恢复;
@HouseIDs dbo.TYPE_TABLE_intID READONLY,
@EstateID [int]=NULL,
@BuildingID [bigint]=NULL,
@ExcludeRoomNumber [int]=-99,
@ExcludeFloorNumber [int]=-99,
@RoomNo [varchar](50)=NULL,
@UnitName [nvarchar](50)=NULL,
@SpecialRoomNo [varchar](50)=NULL,
@IsSpecialRoomNo BIT=0,
@HouseRightName NVARCHAR(500)=NULL,
@IsNewHouse [bit]=NULL,
@IsDuplexHouse [bit]=0,
@PropertyUsage [int]=NULL,
@HouseTypeImgID [int]=NULL,
@ShareArea [numeric](18, 2)=0,
@BuildingArea [numeric](18, 2)=0,
@ActualArea [numeric](18, 2)=0,
@HouseType [int]=NULL,
@Floor [int]=NULL,
@TotalFloor [int]=NULL,
@FloorName [varchar](50)=NULL,
@Direction INT=NULL,
@RoomNumber [int]=0,
@HallNumber [int]=0,
@ToiletNumber [int]=0,
@BalconyNumber [int]=0,
@KitchenNumber [int]=0,
@Terrace [nvarchar](50)=NULL,
@Garden [nvarchar](50)=NULL,
@GardenNumber INT=0,  --add by yujf 2018-06-13
@Parking [int]=NULL,
@ParkingLocation [nvarchar](50)=NULL,
@DataSource [varchar](50)=NULL,
@IsLock [bit]=NULL,
@IsHouseTypeImgLinked BIT=NULL,
@ModuleType INT=NULL,
@OperationItem INT=NULL,
@UserName NVARCHAR(50)=NULL,
@UserNo VARCHAR(50)=NULL,
@BatchInsert_FloorFrom INT=NULL, --批量新增房间功能 楼层起始
@BatchInsert_FloorTo INT=NULL,	 --批量新增房间功能 楼层结束
@BatchInsert_RoomNoFrom VARCHAR(10)=NULL,--批量新增房间功能 房间号起始
@BatchInsert_RoomNoTo VARCHAR(10)=NULL,	 --批量新增房间功能 房间号结束
@IsPublicHouse [bit]=0,
@AreaNetRate decimal(18,2) =NULL,
@FloorHeight decimal(18,2)=NULL,
@FloorID int=NULL,
@NamePrefix VARCHAR(50)=NULL,
@NoPublicSale  bit=NULL,
@NoPublicRent  bit=NULL

AS
BEGIN


	DECLARE @CityID INT=(SELECT CityID FROM [dbo].[EST_Estate] WHERE EstateID=@EstateID)
	DECLARE @BuildingType NVARCHAR(20)=(SELECT B.[ItemName] FROM [dbo].[EST_Building] A WITH(NOLOCK)
										INNER JOIN [dbo].[CFG_EnumItem] B WITH(NOLOCK)
										ON A.BuildingType=B.ItemID
										WHERE A.BuildingID=@BuildingID)

    -- add by tongsl 2020-09-07  广州需要加上一手楼盘默认房间是一手新房
	IF (SELECT MarketLevel FROM [dbo].[EST_Estate] WITH(NOLOCK)  WHERE EstateID=@EstateID)<>3
BEGIN
	 SET @IsNewHouse=1
END

	--add by yujf 2018-06-14
	IF @HouseTypeImgID>0
BEGIN
		SET @IsHouseTypeImgLinked=1
END

	--批量新增
	IF @OperationType='BATCHADD' AND @BuildingType<>'车位' AND @EstateID IS NOT NULL AND @BuildingID IS NOT NULL
	   AND @BatchInsert_FloorFrom IS NOT NULL AND @BatchInsert_RoomNoFrom IS NOT NULL --批量新增
BEGIN

		--排除的房间号
		IF(@ExcludeRoomNumber is NULL or @ExcludeRoomNumber <= 0)
BEGIN
		SET @ExcludeRoomNumber=-99
END

		--排除的楼层
		IF(@ExcludeFloorNumber is NULL or @ExcludeFloorNumber <= 0)
BEGIN
		SET @ExcludeFloorNumber=-99
END

		--将字符转换成数字
		DECLARE @IntF_From INT=@BatchInsert_FloorFrom
		DECLARE @IntF_To INT=ISNULL(@BatchInsert_FloorTo,@IntF_From)
		DECLARE @IntR_From INT=CASE WHEN ISNUMERIC(@BatchInsert_RoomNoFrom)=1
									THEN CONVERT(INT,@BatchInsert_RoomNoFrom)
									ELSE (SELECT ASCII(UPPER(@BatchInsert_RoomNoFrom)))
END
		DECLARE @IntR_To INT=CASE WHEN ISNUMERIC(@BatchInsert_RoomNoTo)=1
								  THEN CONVERT(INT,@BatchInsert_RoomNoTo)
								  ELSE (SELECT ISNULL(ASCII(UPPER(@BatchInsert_RoomNoTo)),@IntR_From))
END

CREATE TABLE #HouseIDs(HouseID BIGINT)	--需要返回HouseID
CREATE TABLE #RoomNo(BuildingID BigInt,RoomNo VARCHAR(50),Floor INT,RoomSequence VARCHAR(20)) --生成的RoomNo

--循环生成房间号
    WHILE @IntF_From<=@IntF_To
BEGIN
			WHILE @IntR_From<=@IntR_To
BEGIN
			  --不包含排除的房间号/楼层 插入临时表
				IF(CHARINDEX(CONVERT(VARCHAR(10),@ExcludeRoomNumber), CONVERT(VARCHAR(10),@IntR_From))<=0
				AND CHARINDEX(CONVERT(VARCHAR(10),@ExcludeFloorNumber), CONVERT(VARCHAR(10),@IntF_From))<=0)
BEGIN
INSERT INTO #RoomNo
SELECT @BuildingID,
    RIGHT('00'+CONVERT(VARCHAR(10),@IntF_From),2)
    +CASE WHEN ISNUMERIC(@BatchInsert_RoomNoFrom)=1
    THEN  RIGHT('00'+CONVERT(VARCHAR(10),@IntR_From),2)
    ELSE CHAR(@IntR_From) END
						,@IntF_From
						,CASE WHEN ISNUMERIC(@BatchInsert_RoomNoFrom)=1
						THEN  RIGHT('00'+CONVERT(VARCHAR(10),@IntR_From),2)
						ELSE CHAR(@IntR_From) END AS RoomSequence

END
				SET @IntR_From=@IntR_From+1
END

			SET @IntF_From=@IntF_From+1  --层递增
			SET @IntR_From =CASE WHEN ISNUMERIC(@BatchInsert_RoomNoFrom)=1
									THEN CONVERT(INT,@BatchInsert_RoomNoFrom)
									ELSE (SELECT ASCII(UPPER(@BatchInsert_RoomNoFrom)))
END --房间号需要初始化
END

		--IF NOT EXISTS(SELECT TOP 1 * FROM dbo.EST_House A JOIN #RoomNo B
		--			  ON A.BuildingID=B.BuildingID AND A.RoomNo=B.RoomNo  WHERE A.IsDelete=0 ) --不存在重复房号
		--BEGIN

			DECLARE @BatchHouseID BIGINT --插入House表返回的自增数字

			--总楼层直接从Building表取
			SET @TotalFloor=(SELECT TotalFloors FROM [dbo].[EST_Building] WITH(NOLOCK) WHERE BuildingID=@BuildingID)

			DECLARE @I INT=1 --循环起始值

			WHILE @I<=(SELECT COUNT(*) FROM #RoomNo)  --开始循环插入House表
BEGIN

			    --先判断房号是否存在,存在就跳过，不存在插入
				IF NOT EXISTS(SELECT TOP 1 * FROM dbo.EST_House A
										INNER JOIN (SELECT *,ROW_NUMBER() OVER(ORDER BY RoomNo) AS Num FROM #RoomNo) B
										ON A.BuildingID=B.BuildingID AND A.RoomNo=B.RoomNo  WHERE A.IsDelete=0 AND Num=@I)
BEGIN

				--得到HouseID
				SET @BatchHouseID=NEXT VALUE FOR dbo.Seq_HouseID

				INSERT INTO [dbo].[EST_House]
				(
				[HouseID],
				EstateID, BuildingID, RoomNo,HouseRightName,IsNewHouse, BuildingArea, ActualArea,Floor,
				TotalFloor,
				GardenNumber,HouseTypeImgID,ShareArea,KitchenNumber,  --add by yujf 2018-06-13
				Direction,[RoomNumber],[HallNumber],[ToiletNumber],[BalconyNumber],
				IsLock, IsRecycleBin, IsDelete, IsHouseTypeImgLinked, CreateUserNo, CreateUserName,
				CreateTime, UpdateUserNo, UpdateUserName, UpdateTime,RoomSequence,IsPublicHouse,AreaNetRate,FloorHeight,FloorID,FloorName,NoPublicSale,NoPublicRent)
SELECT
    @BatchHouseID,
    @EstateID, @BuildingID, RoomNo,RoomNo,@IsNewHouse,@BuildingArea, @ActualArea,Floor,
    @TotalFloor,
    @GardenNumber,@HouseTypeImgID,@ShareArea,@KitchenNumber,
    @Direction,@RoomNumber,@HallNumber,@ToiletNumber,@BalconyNumber,
    @IsLock, IsRecycleBin=0, IsDelete=0, IsHouseTypeImgLinked=@IsHouseTypeImgLinked,
    CreateUserNo=@UserNo, CreateUserName=@UserName,
    CreateTime=GETDATE(), UpdateUserNo=@UserNo, UpdateUserName=@UserName, UpdateTime=GETDATE(),RoomSequence,@IsPublicHouse
        ,@AreaNetRate,@FloorHeight,ISNULL((SELECT TOP 1 [FloorID] FROM [dbo].[EST_BuildingFloor] WHERE [BuildingID]=@BuildingID AND [FloorName]=CONVERT(varchar(50),Floor)),0)
        ,convert(varchar(50),Floor),@NoPublicSale,@NoPublicRent
FROM
    (SELECT *,ROW_NUMBER() OVER(ORDER BY RoomNo) AS Num FROM #RoomNo) A
WHERE Num=@I

      --生成ORM Code
    INSERT INTO [dbo].[ORM_HouseID]
(HouseID,[HouseCode], APlusID, CreateTime, UpdateTime)
VALUES
    (@BatchHouseID,
    dbo.F_Get36xCode('H'+LEFT(CONVERT(VARCHAR(50),@CityID),4),@BatchHouseID,6),  --房间代码
    NEWID(),
    GETDATE(), GETDATE())

    IF @HouseTypeImgID>0 --add by yujf 2018-06-14
BEGIN
INSERT INTO [dbo].[ORM_House_HouseTypeImg]
(HouseID, HouseTypeImgID, CreateTime, UpdateTime)
VALUES
    (@BatchHouseID, @HouseTypeImgID, GETDATE(), GETDATE())
END

				--将HouseID插入临时表
INSERT INTO #HouseIDs
SELECT @BatchHouseID
END
				--循环+1
				SET @I=@I+1
END
		--END


		--统计房间数
UPDATE A
SET A.[RoomNumber]=B.Num
    FROM [dbo].[EST_Building] A WITH(NOLOCK)
    JOIN
    (
    SELECT BuildingID,SUM(CASE WHEN [IsRecycleBin]=0 AND [IsDelete]=0 THEN 1 ELSE 0 END) AS Num
    FROM [dbo].[EST_House] WITH(NOLOCK)
    WHERE BuildingID=@BuildingID --AND [IsRecycleBin]=0 AND [IsDelete]=0
    GROUP BY BuildingID
    ) B
ON A.BuildingID=B.BuildingID
WHERE ISNULL(A.[RoomNumber],0)<>B.Num



--返回HouseID
SELECT * FROM #HouseIDs

END



	IF @OperationType='ADD'  --新增单条
BEGIN
BEGIN TRAN
			--新增单个房源时，增加判定规则需要与回收站进行匹配，
			--如果有城区、楼盘名称、栋座单元、房号完全一致的，需提示“当前房源已存在回收站当中，无法新增”

IF NOT EXISTS(SELECT TOP 1 *
					  FROM dbo.EST_House A WITH(NOLOCK)
					   JOIN dbo.EST_Estate B WITH(NOLOCK)
					  ON A.EstateID=B.EstateID
					  WHERE A.IsDelete=0 AND B.EstateID=@EstateID AND A.UnitName=@UnitName
					  AND A.BuildingID=@BuildingID AND A.RoomNo=@RoomNo)

BEGIN
					DECLARE @HouseID BIGINT
					SET @HouseID=NEXT VALUE FOR dbo.Seq_HouseID

					INSERT INTO dbo.EST_House
					([HouseID],
					EstateID, BuildingID, RoomNo, UnitName, SpecialRoomNo, IsSpecialRoomNo,HouseRightName,IsNewHouse, IsDuplexHouse,
					PropertyUsage, HouseTypeImgID, ShareArea, BuildingArea, ActualArea, HouseType, Floor, TotalFloor,
					FloorName, Direction, RoomNumber, HallNumber, ToiletNumber, BalconyNumber, KitchenNumber, Terrace,
					Garden, GardenNumber,
					Parking, ParkingLocation, DataSource, IsLock, IsRecycleBin, IsDelete,IsHouseTypeImgLinked,CreateUserNo,CreateUserName, CreateTime,UpdateUserNo,UpdateUserName, UpdateTime,
					RoomSequence,IsPublicHouse,AreaNetRate,FloorHeight,FloorID,NoPublicSale,NoPublicRent
					)
					VALUES
					(@HouseID,
					@EstateID, @BuildingID, @RoomNo, @UnitName, @SpecialRoomNo, @IsSpecialRoomNo,@HouseRightName,@IsNewHouse, @IsDuplexHouse,
					@PropertyUsage, @HouseTypeImgID, ISNULL(@ShareArea,0), ISNULL(@BuildingArea,0), ISNULL(@ActualArea,0), @HouseType, @Floor, @TotalFloor,
					convert(varchar(50),@Floor), @Direction, @RoomNumber, @HallNumber, @ToiletNumber, @BalconyNumber, @KitchenNumber, @Terrace,
					@Garden,@GardenNumber,
					@Parking, @ParkingLocation, @DataSource, @IsLock, 0, 0,@IsHouseTypeImgLinked,@UserNo,@UserName, GETDATE(), @UserNo,@UserName,GETDATE(),
					CASE WHEN @BuildingType='车位' THEN @RoomNo ELSE
					(CASE WHEN LEN(@RoomNo)>3 THEN SUBSTRING(@RoomNo,3,10)
					ELSE CASE WHEN  LEN(@RoomNo)=3 THEN SUBSTRING(@RoomNo,2,10) ELSE @RoomNo END END ) END,@IsPublicHouse,@AreaNetRate,@FloorHeight,
					ISNULL((SELECT TOP 1 [FloorID] FROM [dbo].[EST_BuildingFloor] WHERE [BuildingID]=@BuildingID AND [FloorName]=convert(varchar(50),@Floor)),0),
					@NoPublicSale,@NoPublicRent
					)

					INSERT INTO [dbo].[ORM_HouseID]
				 (HouseID,[HouseCode], APlusID, CreateTime, UpdateTime)
					VALUES
					(@HouseID,
					dbo.F_Get36xCode('H'+LEFT(CONVERT(VARCHAR(50),@CityID),4),@HouseID,6), --房间代码
					NEWID(),
					GETDATE(), GETDATE()
					)

					IF @HouseTypeImgID>0 --add by yujf 2018-06-14
BEGIN
INSERT INTO [dbo].[ORM_House_HouseTypeImg]
(HouseID, HouseTypeImgID, CreateTime, UpdateTime)
VALUES
    (@HouseID, @HouseTypeImgID, GETDATE(), GETDATE())
END



					--统计房间数
UPDATE A
SET A.[RoomNumber]=B.Num
    FROM [dbo].[EST_Building] A WITH(NOLOCK)
    JOIN
    (
    SELECT BuildingID,SUM(CASE WHEN [IsRecycleBin]=0 AND [IsDelete]=0 THEN 1 ELSE 0 END) AS Num
    FROM [dbo].[EST_House]  WITH(NOLOCK)
    WHERE BuildingID=@BuildingID --AND [IsRecycleBin]=0 AND [IsDelete]=0
    GROUP BY BuildingID
    ) B
ON A.BuildingID=B.BuildingID
WHERE ISNULL(A.[RoomNumber],0)<>B.Num



SELECT @HouseID
END
ELSE
BEGIN
SELECT '存在重复房间，添加失败'
END
COMMIT TRAN
END


	IF @OperationType='UPDATE' AND (SELECT COUNT(*) FROM @HouseIDs)=1 --修改
BEGIN
BEGIN TRAN

UPDATE A
SET
    EstateID=@EstateID,
    BuildingID=@BuildingID,
    RoomNo=@RoomNo,
    UnitName=@UnitName, -----不更新 20180801
    SpecialRoomNo=@SpecialRoomNo,
    IsSpecialRoomNo=@IsSpecialRoomNo,
    HouseRightName=@HouseRightName,
    IsNewHouse=@IsNewHouse,
    IsDuplexHouse=@IsDuplexHouse,
    PropertyUsage=@PropertyUsage,
    HouseTypeImgID=@HouseTypeImgID,
    ShareArea=ISNULL(@ShareArea,0),
    BuildingArea=ISNULL(@BuildingArea,0),
    ActualArea=ISNULL(@ActualArea,0),
    HouseType=@HouseType,
    Floor=@Floor,
    TotalFloor=@TotalFloor,
    FloorName=@FloorName,
    Direction=@Direction,         --修改时不需要这些 yujf 2017-07-31
    RoomNumber=@RoomNumber,       --修改时不需要这些 yujf 2017-07-31
    HallNumber=@HallNumber,       --修改时不需要这些 yujf 2017-07-31
    ToiletNumber=@ToiletNumber,   --修改时不需要这些 yujf 2017-07-31
    BalconyNumber=@BalconyNumber, --修改时不需要这些 yujf 2017-07-31
    KitchenNumber=@KitchenNumber, --修改时不需要这些 yujf 2017-07-31
    Terrace=@Terrace,
    Garden=@Garden,
    GardenNumber=@GardenNumber,
    Parking=@Parking,
    ParkingLocation=@ParkingLocation,
    DataSource=@DataSource,
    IsLock=@IsLock,
    --IsHouseTypeImgLinked=@IsHouseTypeImgLinked,  --修改时不需要这些 yujf 2017-08-24
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName,
    UpdateTime=GETDATE(),
    IsPublicHouse=@IsPublicHouse,
    AreaNetRate=@AreaNetRate,
    FloorHeight=@FloorHeight,
    FloorID=ISNULL((SELECT TOP 1 [FloorID] FROM [dbo].[EST_BuildingFloor] WITH(NOLOCK) WHERE [BuildingID]=@BuildingID AND [FloorName]=convert(varchar(50),@Floor)),0),
    NoPublicSale=@NoPublicSale,
    NoPublicRent=@NoPublicRent
    FROM [dbo].[EST_House] A
			JOIN @HouseIDs B ON A.HouseID=B.ID

    IF @HouseTypeImgID>0 --add by yujf 2018-06-14
BEGIN
UPDATE A
SET A.[HouseTypeImgID]=@HouseTypeImgID
    FROM
				[dbo].[ORM_House_HouseTypeImg] A WITH(NOLOCK)
    JOIN @HouseIDs B ON A.HouseID=B.ID

    IF (SELECT MarketLevel FROM [dbo].[EST_Estate] WITH(NOLOCK) WHERE EstateID=@EstateID)<>3
BEGIN
UPDATE A
SET  A.[RoomNumber]=C.[RoomNumber]
  ,A.[HallNumber]=C.[HallNumber]
  ,A.[ToiletNumber]=C.[ToiletNumber]
  ,A.[BalconyNumber]=C.[BalconyNumber]
  ,A.[KitchenNumber]=C.[KitchenNumber]
  ,A.UpdateTime=GETDATE()
    FROM
					[dbo].[EST_House] A  WITH(NOLOCK)
    JOIN @HouseIDs B ON A.HouseID=B.ID
    JOIN [dbo].[EST_HouseTypeImg] C WITH(NOLOCK)
ON A.[HouseTypeImgID]=C.[HouseTypeImgID]
WHERE  A.[HouseTypeImgID]=@HouseTypeImgID
END

END


			--统计房间数
UPDATE A
SET A.[RoomNumber]=B.Num
    FROM [dbo].[EST_Building] A WITH(NOLOCK)
    JOIN
    (
    SELECT BuildingID,SUM(CASE WHEN [IsRecycleBin]=0 AND [IsDelete]=0 THEN 1 ELSE 0 END) AS Num
    FROM [dbo].[EST_House]  WITH(NOLOCK)
    WHERE BuildingID=@BuildingID --AND [IsRecycleBin]=0 AND [IsDelete]=0
    GROUP BY BuildingID
    ) B
ON A.BuildingID=B.BuildingID
WHERE ISNULL(A.[RoomNumber],0)<>B.Num



    COMMIT TRAN

END

	IF @OperationType='DELETE' AND (SELECT COUNT(*) FROM @HouseIDs)>0 --删除
BEGIN
BEGIN TRAN
UPDATE A
SET
    [IsDelete]=1,
    UpdateTime=GETDATE(),
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName
FROM
    [dbo].[EST_House] A WITH(NOLOCK)
    JOIN @HouseIDs B
ON A.HouseID=B.ID

    COMMIT TRAN
END

	IF @OperationType='TRASH' AND (SELECT COUNT(*) FROM @HouseIDs)>0 --回收站
BEGIN
BEGIN TRAN
UPDATE A
SET
    IsRecycleBin=1,
    UpdateTime=GETDATE(),
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName
    FROM
			[dbo].[EST_House] A WITH(NOLOCK)
    JOIN @HouseIDs B
ON A.HouseID=B.ID

--删除户型图关系
DELETE FROM [dbo].[ORM_House_HouseTypeImg] WHERE [HouseID] IN
    (
    SELECT ID FROM @HouseIDs
    )
UPDATE [EST_House] SET UpdateTime= GETDATE(),[IsHouseTypeImgLinked] = 0 WHERE [HouseID] IN
    (
    SELECT ID FROM @HouseIDs
    )

    COMMIT TRAN
END


	IF @OperationType='RESTORE' AND (SELECT COUNT(*) FROM @HouseIDs)>0 --恢复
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
    [dbo].[EST_House] A WITH(NOLOCK)
    JOIN @HouseIDs B
ON A.HouseID=B.ID

--恢复房间时，上级栋座\楼盘也需要级联恢复
UPDATE C
SET
    [IsDelete]=0,
    IsRecycleBin=0,
    UpdateTime=GETDATE(),
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName
FROM
    @HouseIDs A
    JOIN [dbo].[EST_House] B WITH(NOLOCK)
ON A.ID=B.HouseID
    JOIN Est_Building C WITH(NOLOCK)
ON B.BuildingID=C.BuildingID
WHERE C.[IsDelete]=1 OR C.IsRecycleBin=1

UPDATE C
SET
    [IsDelete]=0,
    IsRecycleBin=0,
    UpdateTime=GETDATE(),
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName
FROM
    @HouseIDs A
    JOIN [dbo].[EST_House] B WITH(NOLOCK)
ON A.ID=B.HouseID
    JOIN Est_Estate C WITH(NOLOCK)
ON B.EstateID=C.EstateID
WHERE C.[IsDelete]=1 OR C.IsRecycleBin=1


    COMMIT TRAN
END

	-----------------------------更新EST_Building表中RoomNumber Begin---------------------------------
	--IF @OperationType IN ('BATCHADD','ADD','UPDATE')
	--BEGIN

	--	UPDATE A
	--	SET A.[RoomNumber]=B.Num
	--	FROM [dbo].[EST_Building] A
	--	JOIN
	--		(
	--		SELECT BuildingID,SUM(CASE WHEN [IsRecycleBin]=0 AND [IsDelete]=0 THEN 1 ELSE 0 END) AS Num
	--		FROM [dbo].[EST_House]
	--		WHERE BuildingID=@BuildingID --AND [IsRecycleBin]=0 AND [IsDelete]=0
	--		GROUP BY BuildingID
	--		) B
	--	ON A.BuildingID=B.BuildingID
	--	WHERE ISNULL(A.[RoomNumber],0)<>B.Num

	--END


	IF @OperationType IN ('DELETE','TRASH','RESTORE')
BEGIN

SELECT DISTINCT BuildingID
INTO #TempBuildingID
FROM
    [dbo].[EST_House] A WITH(NOLOCK)
    JOIN @HouseIDs B ON A.HouseID=B.ID

UPDATE A
SET A.[RoomNumber]=B.Num
    FROM [dbo].[EST_Building] A WITH(NOLOCK)
    JOIN
    (
    SELECT BuildingID,SUM(CASE WHEN [IsRecycleBin]=0 AND [IsDelete]=0 THEN 1 ELSE 0 END) AS Num
    FROM [dbo].[EST_House] WITH(NOLOCK)
    WHERE BuildingID IN (SELECT BuildingID FROM #TempBuildingID )
    --AND [IsRecycleBin]=0 AND [IsDelete]=0
    GROUP BY BuildingID
    ) B
ON A.BuildingID=B.BuildingID
WHERE ISNULL(A.[RoomNumber],0)<>B.Num

END

	-----------------------------更新EST_Building表中RoomNumber End-----------------------------------

	--批量新增车位
	IF @OperationType='BATCHADD'  AND @BuildingType='车位' AND @EstateID IS NOT NULL AND @BuildingID IS NOT NULL
	   AND  @BatchInsert_RoomNoFrom IS NOT NULL AND  @BatchInsert_RoomNoTo IS NOT NULL --批量新增车位
BEGIN

		--将字符转换成数字
		DECLARE @IntPackingR_From INT=CONVERT(INT,@BatchInsert_RoomNoFrom)
		DECLARE @IntPackingR_To INT=CONVERT(INT,@BatchInsert_RoomNoTo)

CREATE TABLE #PackingHouseIDs(HouseID BIGINT)	--需要返回HouseID
CREATE TABLE #PackingRoomNo(BuildingID BigInt,RoomNo VARCHAR(50),Floor INT,RoomSequence VARCHAR(20)) --生成的RoomNo
CREATE TABLE #PackingHouse(HouseID BigInt,RoomNo VARCHAR(50)) --生成的RoomNo

--循环生成房间号
    WHILE @IntPackingR_From<=@IntPackingR_To
BEGIN
INSERT INTO #PackingRoomNo
SELECT @BuildingID
     ,ISNULL(@NamePrefix,'')+Convert(varchar(50),@IntPackingR_From)
     ,@Floor
     ,@IntPackingR_From AS RoomSequence

    SET @IntPackingR_From=@IntPackingR_From+1
END

		-- IF NOT EXISTS(SELECT TOP 1 * FROM dbo.EST_House A JOIN #PackingRoomNo B
					 --  ON A.BuildingID=B.BuildingID AND A.RoomNo=B.RoomNo  WHERE A.IsDelete=0) --不存在重复房号

			DECLARE @BatchPackingHouseID BIGINT --插入House表返回的自增数字

			--总楼层直接从Building表取
			SET @TotalFloor=1--(SELECT TotalFloors FROM [dbo].[EST_Building] WHERE BuildingID=@BuildingID)

			DECLARE @PackingI INT=1 --循环起始值

			WHILE @PackingI<=(SELECT COUNT(*) FROM #PackingRoomNo)  --开始循环插入House表
BEGIN
			 --先判断房号是否存在,存在就跳过，不存在插入 20220817
				IF NOT EXISTS(SELECT TOP 1 * FROM dbo.EST_House  A  WITH(NOLOCK) JOIN (SELECT *,ROW_NUMBER() OVER(ORDER BY RoomNo) AS Num FROM #PackingRoomNo) B
					  ON A.BuildingID=B.BuildingID AND A.RoomNo=B.RoomNo and B.Num=@PackingI  WHERE A.IsDelete=0)
BEGIN
					--得到HouseID
					SET @BatchPackingHouseID=NEXT VALUE FOR dbo.Seq_HouseID

					INSERT INTO #PackingHouse
					(HouseID,RoomNo)
SELECT
    @BatchPackingHouseID,RoomNo
FROM
    (SELECT *,ROW_NUMBER() OVER(ORDER BY RoomNo) AS Num FROM #PackingRoomNo) A
WHERE Num=@PackingI

      --将HouseID插入临时表
    INSERT INTO #PackingHouseIDs
SELECT @BatchPackingHouseID
END
				--循环+1
				SET @PackingI=@PackingI+1
END

INSERT INTO [dbo].[EST_House]
(
    [HouseID],
     EstateID, BuildingID, RoomNo,HouseRightName,IsNewHouse, BuildingArea, ActualArea,Floor,
     TotalFloor,
     GardenNumber,HouseTypeImgID,ShareArea,KitchenNumber,  --add by yujf 2018-06-13
     Direction,[RoomNumber],[HallNumber],[ToiletNumber],[BalconyNumber],
     IsLock, IsRecycleBin, IsDelete, IsHouseTypeImgLinked, CreateUserNo, CreateUserName,
     CreateTime, UpdateUserNo, UpdateUserName, UpdateTime,RoomSequence,IsPublicHouse,AreaNetRate,FloorHeight,FloorID)
SELECT
    HouseID,
    @EstateID, @BuildingID, RoomNo,RoomNo,@IsNewHouse,@BuildingArea, @ActualArea,@Floor,
    @TotalFloor,
    @GardenNumber,@HouseTypeImgID,@ShareArea,@KitchenNumber,
    @Direction,@RoomNumber,@HallNumber,@ToiletNumber,@BalconyNumber,
    @IsLock, IsRecycleBin=0, IsDelete=0, IsHouseTypeImgLinked=@IsHouseTypeImgLinked,
    CreateUserNo=@UserNo, CreateUserName=@UserName,
    CreateTime=GETDATE(), UpdateUserNo=@UserNo, UpdateUserName=@UserName, UpdateTime=GETDATE(),RoomNo,@IsPublicHouse,@AreaNetRate,@FloorHeight,@FloorID
FROM #PackingHouse

    INSERT INTO [dbo].[ORM_HouseID]
(HouseID,[HouseCode], APlusID, CreateTime, UpdateTime)
SELECT HouseID,
       dbo.F_Get36xCode('H'+LEFT(CONVERT(VARCHAR(50),@CityID),4),HouseID,6),  --房间代码
       NEWID(),
       GETDATE(), GETDATE() FROM #PackingHouse
-- END


--统计房间数
UPDATE A
SET A.[RoomNumber]=B.Num
    FROM [dbo].[EST_Building] A WITH(NOLOCK)
    JOIN
    (
    SELECT BuildingID,SUM(CASE WHEN [IsRecycleBin]=0 AND [IsDelete]=0 THEN 1 ELSE 0 END) AS Num
    FROM [dbo].[EST_House] WITH(NOLOCK)
    WHERE BuildingID=@BuildingID --AND [IsRecycleBin]=0 AND [IsDelete]=0
    GROUP BY BuildingID
    ) B
ON A.BuildingID=B.BuildingID
WHERE ISNULL(A.[RoomNumber],0)<>B.Num



--返回HouseID
SELECT * FROM #PackingHouseIDs

END

END







GO



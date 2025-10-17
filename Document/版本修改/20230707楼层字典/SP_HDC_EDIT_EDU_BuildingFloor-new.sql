

/****** Object:  StoredProcedure [dbo].[SP_HDC_EDIT_EDU_BuildingFloor]    Script Date: 2023/7/7 10:28:32 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

























 
ALTER PROC [dbo].[SP_HDC_EDIT_EDU_BuildingFloor]
@OperationType VARCHAR(50)=NULL,    --ADD:新增  UPDATE:修改  DELETE：删除
@FloorIDs [dbo].[TYPE_TABLE_intID] READONLY, 
@FloorID int=NULL,
@BuildingID bigint=NULL,
@FloorName nvarchar(20)= NULL,
@MappingFloorID bigint= NULL,
@PropertyUsage int = NULL,
@RoomNoRule int = NULL,
@PropertyRightYears int = NULL,
@ElectricityType nvarchar(10)= NULL,
@WaterType nvarchar(10)= NULL,
@PropertyManagementFeeDesc nvarchar(50)= NULL,
@ElevatorNumber int = NULL,
@ElevatorRoomNumber int = NULL,
@FloorHight decimal(18, 2)= NULL,
@FloorArea decimal(18, 2)= NULL,
@AirConditioningOpenTime nvarchar(100)= NULL,
@AirFeeType int = NULL,
@AirFeeDesc nvarchar(100)= NULL,
@FloorDESC nvarchar(100)= NULL,
@IsOnlyRent bit = NULL,
@NoPublic bit = NULL,
@IsDelete bit = NULL,
@UserNo varchar(50)= NULL,
@UserName nvarchar(50)= NULL,
@EstateBusinessType varchar(20) = NULL,
@StartFloor int = NULL,
@TotalFloors int = NULL
AS
BEGIN

	IF @OperationType='ADD'  AND NOT EXISTS(SELECT te.FloorName FROM  [dbo].[EST_BuildingFloor] te
	 WITH(NOLOCK) WHERE te.BuildingID=@BuildingID and te.IsDelete=0 AND te.FloorName=@FloorName)
		 --新增
	BEGIN
		BEGIN TRAN
			DECLARE @BuildingFloorID BIGINT --插入House表返回的自增数字
			SET @BuildingFloorID=NEXT VALUE FOR [dbo].[Seq_BuildingFloorID]
			INSERT INTO [dbo].[EST_BuildingFloor]
			(   [FloorID],
				BuildingID,
				FloorName,
				MappingFloorID,
				PropertyUsage,
				RoomNoRule,
				PropertyRightYears,
				ElectricityType,
				WaterType,
				PropertyManagementFeeDesc,
				ElevatorNumber,
				ElevatorRoomNumber,
				FloorHight,
				FloorArea,
				AirConditioningOpenTime,
				AirFeeDesc,
				AirFeeType,
				FloorDESC,
				IsOnlyRent,
				NoPublic,
				IsDelete,
				CreateUserNo,
				CreateUserName,
				CreateTime,
				UpdateUserNo,
				UpdateUserName,
				UpdateTime,
				EstateBusinessType)

			SELECT @BuildingFloorID,
			    @BuildingID,
				@FloorName,
				@MappingFloorID,
				@PropertyUsage,
				@RoomNoRule,
				@PropertyRightYears,
				@ElectricityType,
				@WaterType,
				@PropertyManagementFeeDesc,
				@ElevatorNumber,
				@ElevatorRoomNumber,
				@FloorHight,
				@FloorArea,
				@AirConditioningOpenTime,
				@AirFeeDesc,
				@AirFeeType,
				@FloorDESC,
				@IsOnlyRent,
				@NoPublic,
				@IsDelete,
				@UserNo,
				@UserName,
				GETDATE(),
				@UserNo,
				@UserName,
				GETDATE(),
				@EstateBusinessType
				FROM  [dbo].[EST_Building] WHERE  BuildingID=@BuildingID
			--新增关系表
           INSERT INTO  [dbo].[ORM_Building_Floor]([FloorID],[APlusID],[CreateTime],[UpdateTime])
		   VALUES(@BuildingFloorID,NEWID(),GETDATE(),GETDATE())

		   --更新[MappingFloorID] 20230707 前端传入
		  --UPDATE A SET A.[MappingFloorID]=B.[MappingFloorID]
		  --FROM [dbo].[EST_BuildingFloor] A WITH(NOLOCK)
		  --INNER JOIN [dbo].[EST_MappingFloor] B WITH(NOLOCK)
		  --ON A.[FloorName]=B.[FloorName]
		  --WHERE  A.[BuildingID]=@BuildingID AND A.[IsDelete]=0 AND B.[IsDelete]=0 AND A.[MappingFloorID]<>B.[MappingFloorID]

		   SELECT @BuildingFloorID

		COMMIT TRAN

	END
	
	IF @OperationType='BATCHADD'  --新增
	BEGIN
	
		CREATE TABLE #FloorNames(FloorID bigint,BuildingID bigint,FloorName nvarchar(20)) --生成的#FloorNames
		DECLARE @indexFloor int
		DECLARE @BatchAddFloorID BIGINT --插入House表返回的自增数字
		SET @indexFloor=@StartFloor
		BEGIN TRAN
			WHILE @indexFloor<=@TotalFloors
				BEGIN 
					IF(@indexFloor<>0)
					BEGIN
						SET @BatchAddFloorID=NEXT VALUE FOR [dbo].[Seq_BuildingFloorID]
						INSERT INTO #FloorNames(FloorID,BuildingID,FloorName) values(@BatchAddFloorID,@BuildingID,@indexFloor)
					END
					SET @indexFloor=@indexFloor+1
				END
				
		   --新增关系表
           INSERT INTO  [dbo].[ORM_Building_Floor]([FloorID],[APlusID],[CreateTime],[UpdateTime])
		   SELECT 
			    f.FloorID,NEWID(),GETDATE(),GETDATE()
			FROM #FloorNames f LEFT JOIN   [dbo].[EST_Building] bu ON f.BuildingID=bu.BuildingID WHERE  bu.BuildingID=@BuildingID
				and f.FloorName NOT IN (SELECT te.FloorName FROM  [dbo].[EST_BuildingFloor] te WHERE te.BuildingID=@BuildingID and te.IsDelete=0)

			INSERT INTO [dbo].[EST_BuildingFloor]
			(
		    	FloorID,
				BuildingID,
				FloorName,
				MappingFloorID,
				PropertyUsage,
				RoomNoRule,
				PropertyRightYears,
				ElectricityType,
				WaterType,
				PropertyManagementFeeDesc,
				ElevatorNumber,
				ElevatorRoomNumber,
				FloorHight,
				FloorArea,
				AirConditioningOpenTime,
				AirFeeDesc,
				AirFeeType,
				FloorDESC,
				IsOnlyRent,
				NoPublic,
				IsDelete,
				CreateUserNo,
				CreateUserName,
				CreateTime,
				UpdateUserNo,
				UpdateUserName,
				UpdateTime,
				EstateBusinessType)

			SELECT 
			    f.FloorID,
				f.BuildingID,
				f.FloorName,
				@MappingFloorID,
				@PropertyUsage,
				@RoomNoRule,
				@PropertyRightYears,
				@ElectricityType,
				@WaterType,
				@PropertyManagementFeeDesc,
				@ElevatorNumber,
				@ElevatorRoomNumber,
				@FloorHight,
				@FloorArea,
				@AirConditioningOpenTime,
				@AirFeeDesc,
				@AirFeeType,
				@FloorDESC,
				@IsOnlyRent,
				@NoPublic,
				@IsDelete,
				@UserNo,
				@UserName,
				GETDATE(),
				@UserNo,
				@UserName,
				GETDATE(),
				@EstateBusinessType
				FROM #FloorNames f left join   [dbo].[EST_Building] bu on f.BuildingID=bu.BuildingID WHERE  bu.BuildingID=@BuildingID
				and f.FloorName not in (SELECT te.FloorName FROM  [dbo].[EST_BuildingFloor] te WHERE te.BuildingID=@BuildingID and te.IsDelete=0)

		  --更新[MappingFloorID]
		  UPDATE A SET A.[MappingFloorID]=B.[MappingFloorID]
		  FROM [dbo].[EST_BuildingFloor] A WITH(NOLOCK)
		  INNER JOIN [dbo].[EST_MappingFloor] B WITH(NOLOCK)
		  ON A.[FloorName]=B.[FloorName]
		  WHERE  A.[BuildingID]=@BuildingID AND A.[IsDelete]=0 AND B.[IsDelete]=0 AND A.[MappingFloorID]<>B.[MappingFloorID]
				
		COMMIT TRAN 
	END
			

	IF @OperationType='UPDATE' AND (SELECT COUNT(*) FROM @FloorIDs)=1 --修改
	BEGIN
		BEGIN TRAN 
			UPDATE A
			SET 
			BuildingID=@BuildingID,
			FloorName=@FloorName,
			MappingFloorID=@MappingFloorID,
			PropertyUsage=@PropertyUsage,
			RoomNoRule=@RoomNoRule,
			PropertyRightYears=@PropertyRightYears,
			ElectricityType=@ElectricityType,
			WaterType=@WaterType,
			PropertyManagementFeeDesc=@PropertyManagementFeeDesc,
			ElevatorNumber=@ElevatorNumber,
			ElevatorRoomNumber=@ElevatorRoomNumber,
			FloorHight=@FloorHight,
			FloorArea=@FloorArea,
			AirConditioningOpenTime=@AirConditioningOpenTime,
			AirFeeDesc=@AirFeeDesc,
			AirFeeType=@AirFeeType,
			FloorDESC=@FloorDESC,
			IsOnlyRent=@IsOnlyRent,
			NoPublic=@NoPublic,
			IsDelete=@IsDelete, 
			UpdateUserNo=@UserNo,
			UpdateUserName=@UserName,
			UpdateTime=GETDATE(),
			EstateBusinessType=@EstateBusinessType
			FROM 
			[dbo].[EST_BuildingFloor] A
			JOIN @FloorIDs B ON A.FloorID=B.ID
			
			--刷新时间
			UPDATE A
			SET 
			UpdateTime=GETDATE()
			FROM 
			[dbo].[EST_House] A
			JOIN @FloorIDs B ON A.FloorID=B.ID
		COMMIT TRAN

	END
	IF @OperationType='BATCHUPDATE' AND (SELECT COUNT(*) FROM @FloorIDs)=1 --修改
	BEGIN
		BEGIN TRAN 
			UPDATE A
			SET 
			BuildingID=@BuildingID,
			IsDelete=@IsDelete, 
			IsOnlyRent=@IsOnlyRent,
			NoPublic=@NoPublic,
			--MappingFloorID=@MappingFloorID,
			--FloorDESC=@FloorDESC,
			PropertyUsage=@PropertyUsage,
			EstateBusinessType=@EstateBusinessType,
			RoomNoRule=@RoomNoRule,
			AirFeeType=@AirFeeType,
			UpdateUserNo=@UserNo,
			UpdateUserName=@UserName,
			UpdateTime=GETDATE()
			FROM 
			[dbo].[EST_BuildingFloor] A WITH(NOLOCK)
			JOIN @FloorIDs B ON A.FloorID=B.ID

			--刷新时间
			UPDATE A
			SET 
			UpdateTime=GETDATE()
			FROM 
			[dbo].[EST_House] A
			JOIN @FloorIDs B ON A.FloorID=B.ID

		COMMIT TRAN
		END

				IF @OperationType='MULTIPLEBATCHUPDATE'AND (SELECT COUNT(*) FROM @FloorIDs)>=1  --修改
	BEGIN
		BEGIN TRAN 
			UPDATE A
			SET 
			BuildingID=@BuildingID,
			IsDelete=@IsDelete, 
			IsOnlyRent=@IsOnlyRent,
			NoPublic=@NoPublic,
			--MappingFloorID=@MappingFloorID,
			--FloorDESC=@FloorDESC,
			PropertyUsage=@PropertyUsage,
			EstateBusinessType=@EstateBusinessType,
			RoomNoRule=@RoomNoRule,
			AirFeeType=@AirFeeType,
			UpdateUserNo=@UserNo,
			UpdateUserName=@UserName,
			UpdateTime=GETDATE()
			FROM 
			[dbo].[EST_BuildingFloor] A WITH(NOLOCK)
			JOIN @FloorIDs B ON A.FloorID=B.ID

			--刷新时间
			UPDATE A
			SET 
			UpdateTime=GETDATE()
			FROM 
			[dbo].[EST_House] A WITH(NOLOCK)
			JOIN @FloorIDs B ON A.FloorID=B.ID

		COMMIT TRAN
		END
	

	IF @OperationType='DELETE' AND (SELECT COUNT(*) FROM @FloorIDs)>0 --删除
	BEGIN
		BEGIN TRAN
			UPDATE A
			SET 
			[IsDelete]=1,
			UpdateTime=GETDATE()
			FROM 
			[dbo].[EST_BuildingFloor] A WITH(NOLOCK)
			JOIN @FloorIDs B
			ON A.FloorID=B.ID			

		COMMIT TRAN
	END
	
	IF @OperationType='DELETEFORBUILDINGID' --删除
	BEGIN
		BEGIN TRAN
			UPDATE A
			SET 
			[IsDelete]=1,
			UpdateTime=GETDATE()
			FROM 
			[dbo].[EST_BuildingFloor] A WITH(NOLOCK)
			 WHERE 	A.BuildingID=@BuildingID

		COMMIT TRAN
	END


	--更新EST_Building EstateBusinessType
		declare @BuildingEstateBusinessType varchar(20)
		set @BuildingEstateBusinessType=ISNULL(stuff((select distinct ','+Convert(varchar,EstateBusinessType) from [dbo].[EST_BuildingFloor]  WITH(NOLOCK)  where IsDelete=0 and BuildingID=@BuildingID and EstateBusinessType<>0 
        for xml path('')),1,1,'')   ,'')
		
		declare @BuildingOldEstateBusinessType varchar(20)
		set @BuildingOldEstateBusinessType=ISNULL((select Convert(varchar,EstateBusinessType)  from [dbo].[EST_Building] WITH(NOLOCK) where BuildingID=@BuildingID),'')
		IF(@BuildingOldEstateBusinessType<>@BuildingEstateBusinessType)
		BEGIN
		 UPDATE [dbo].[EST_Building] SET EstateBusinessType=@BuildingEstateBusinessType,[UpdateTime]=GETDATE() WHERE BuildingID=@BuildingID
		END
		--更新[dbo].[EST_Estate] EstateBusinessType
		declare @EstateEstateBusinessType varchar(20)
		set @EstateEstateBusinessType=ISNULL(stuff((select distinct ','+Convert(varchar,eb.EstateBusinessType)
										from  [dbo].[EST_BuildingFloor] eb
											where eb.[BuildingID] in
											(
											select [BuildingID] from [dbo].[EST_Building] WITH(NOLOCK)  where [EstateID]  in
											(
											   select [EstateID] from [dbo].[EST_Building] WITH(NOLOCK) where [BuildingID]=@BuildingID
											) 
											and IsDelete=0
											) 
											and eb.IsDelete=0 AND eb.EstateBusinessType<>0 
										   for xml path('')),1,1,'')  ,'') 
										   
		declare @EstateOldEstateBusinessType varchar(20)
		set @EstateOldEstateBusinessType=ISNULL((select top 1 Convert(varchar,EstateBusinessType) from [dbo].[EST_Estate] WITH(NOLOCK)  where [EstateID]  in
											(
											   select [EstateID] from [dbo].[EST_Building]  WITH(NOLOCK) where [BuildingID]=@BuildingID
											) ),'')
       IF(@EstateOldEstateBusinessType<>@EstateEstateBusinessType)
		BEGIN
		 UPDATE  [dbo].[EST_Estate] SET EstateBusinessType=@EstateEstateBusinessType,[UpdateTime]=GETDATE() WHERE [EstateID]  in
											(
											   select [EstateID] from [dbo].[EST_Building] WITH(NOLOCK) where [BuildingID]=@BuildingID
											)
		END
END






















GO



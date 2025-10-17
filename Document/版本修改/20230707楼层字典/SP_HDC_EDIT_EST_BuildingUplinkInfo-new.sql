USE [HDC_MAX]
GO

/****** Object:  StoredProcedure [dbo].[SP_HDC_EDIT_EST_BuildingUplinkInfo]    Script Date: 2023/7/12 16:22:25 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO






ALTER PROC [dbo].[SP_HDC_EDIT_EST_BuildingUplinkInfo]
@OperationType VARCHAR(50)=NULL,    --ADD:新增  UPDATE:修改  DELETE：删除
@IDs [dbo].[TYPE_TABLE_intID] READONLY,
@BuildingID bigint = NULL,
@LowestMappingFloorID int =NULL,
@HighestMappingFloorID  int=NULL,
--@PropertyLevel nvarchar =NULL,
@FloorHight decimal(18, 2) = NULL,
@FloorArea decimal(18, 2) = NULL,
@AreaNetRate decimal(18, 2) = NULL,
@Layout nvarchar(300) = NULL,
@WallOut nvarchar(300) = NULL,
@ElevatorBrand nvarchar(100) = NULL,
@AirConditioning nvarchar(100) = NULL,
@AirFeeDesc nvarchar(100) = NULL,
@Network nvarchar(100) = NULL,
@IsRegisterCompany bit= NULL,
@WellKnownCompany ntext= NULL,
@RegisterAddress nvarchar(100) = NULL,
@ElevatorTotal nvarchar(100) = NULL,
@Parking nvarchar(100) = NULL,
@Developer nvarchar(100) = NULL,
@PropertyCompany nvarchar(100) = NULL,
@Address nvarchar(150) = NULL,
@ParkingFee nvarchar(100) = NULL,
@Infrastructure nvarchar(100) = NULL,
@SupportingFacilities nvarchar(400) = NULL,
@SecuritySystems nvarchar(100) = NULL,
@PropertyCompanyTel nvarchar(100) = NULL,
@SaleCompany nvarchar(100) = NULL,
@SaleTEL nvarchar(50) = NULL,
@AirConditioningType int =NULL,
@AirFeeType int = NULL,
@AirConditioningOpenTime nvarchar(100) = NULL

AS
BEGIN
	IF @OperationType='ADD'  --新增
BEGIN
BEGIN TRAN

INSERT INTO [dbo].[EST_BuildingUplinkInfo]
			(
			BuildingID,
			LowestMappingFloorID,
			HighestMappingFloorID,
			--PropertyLevel,
			FloorHight,
			FloorArea,
			AreaNetRate,
			Layout,
			WallOut,
			ElevatorBrand,
			AirConditioning,
			AirFeeDesc,
			Network,
			IsRegisterCompany,
			WellKnownCompany,
			RegisterAddress,
			ElevatorTotal,
			Parking,
			Developer,
			PropertyCompany,
			Address,
			ParkingFee,
			Infrastructure,
			SupportingFacilities,
			SecuritySystems,
			PropertyCompanyTel,
			SaleCompany,
			SaleTEL,
			AirConditioningType,
			AirFeeType,
			AirConditioningOpenTime)
			VALUES
			(
			@BuildingID,
			@LowestMappingFloorID,
			@HighestMappingFloorID,
			--@PropertyLevel,
			@FloorHight,
			@FloorArea,
			@AreaNetRate,
			@Layout,
			@WallOut,
			@ElevatorBrand,
			@AirConditioning,
			@AirFeeDesc,
			@Network,
			@IsRegisterCompany,
			@WellKnownCompany,
			@RegisterAddress,
			@ElevatorTotal,
			@Parking,
			@Developer,
			@PropertyCompany,
			@Address,
			@ParkingFee,
			@Infrastructure,
			@SupportingFacilities,
			@SecuritySystems,
			@PropertyCompanyTel,
			@SaleCompany,
			@SaleTEL,
			@AirConditioningType,
			@AirFeeType,
			@AirConditioningOpenTime
			)
		COMMIT TRAN

END

	IF @OperationType='UPDATE' AND (SELECT COUNT(*) FROM @IDs)=1 --修改
BEGIN
BEGIN TRAN
UPDATE A
SET
    LowestMappingFloorID=@LowestMappingFloorID,
    HighestMappingFloorID=@HighestMappingFloorID,
    --PropertyLevel=@PropertyLevel,
    FloorHight=@FloorHight,
    FloorArea=@FloorArea,
    AreaNetRate=@AreaNetRate,
    Layout=@Layout,
    WallOut=@WallOut,
    ElevatorBrand=@ElevatorBrand,
    AirConditioning=@AirConditioning,
    AirFeeDesc=@AirFeeDesc,
    Network=@Network,
    IsRegisterCompany=@IsRegisterCompany,
    WellKnownCompany=@WellKnownCompany,
    RegisterAddress=@RegisterAddress,
    ElevatorTotal=@ElevatorTotal,
    Parking=@Parking,
    Developer=@Developer,
    PropertyCompany=@PropertyCompany,
    Address=@Address,
    ParkingFee=@ParkingFee,
    Infrastructure=@Infrastructure,
    SupportingFacilities=@SupportingFacilities,
    SecuritySystems=@SecuritySystems,
    PropertyCompanyTel=@PropertyCompanyTel,
    SaleCompany=@SaleCompany,
    SaleTEL=@SaleTEL,
    AirConditioningType=@AirConditioningType,
    AirFeeType=@AirFeeType,
    AirConditioningOpenTime=@AirConditioningOpenTime
    FROM
			[dbo].[EST_BuildingUplinkInfo] A
			JOIN @IDs B
ON A.BuildingID=B.ID

    COMMIT TRAN

END
END



GO



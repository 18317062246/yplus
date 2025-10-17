
GO

/****** Object:  View [dbo].[V_HDC_EST_Building]    Script Date: 2024/2/5 11:09:47 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO






-- V_HDC_EST_Building ÐÞ¸ÄÊÓÍ¼
alter VIEW [dbo].[V_HDC_EST_Building]
AS

SELECT
    A.BuildingID, A.EstateID, A.BuildingName, A.CertName,
    A.BuildingType, C.ItemName AS BuildingTypeName,
    A.FloorHeightType, E.ItemName AS FloorHeightTypeName,
    A.ArchitectureType, F.ItemName AS ArchitectureTypeName,
    A.UnitNumber, A.RoomNumber,
    A.ElevatorNumber,A.ElevatorRoomNumber, A.TotalFloors,
    A.PropertyManagementFee, A.Longitudes,
    A.Latitudes, A.CompleteYear,
    A.OwnHouseType,
    A.StairType,H.ItemName AS StairTypeName,
    A.StartFloor,
    A.ArchitecturalStructure,
    HeatingType=ISNULL(A.HeatingType,0), --add by hhz 20171220
    A.DataSource,
    A.Sequence,
    A.BasementFloor,
    A.DenyAdd,
    A.DenyUpdate, A.DenyDelete, A.IsInheritUpdate, A.IsRecycleBin,
    A.IsDelete, A.CreateUserNo, A.CreateUserName,
    A.CreateTime, A.UpdateUserNo, A.UpdateUserName, A.UpdateTime,
    A.RoomNoRule,A.ElectricityType,A.WaterType,A.PropertyRightYears,A.IsPublicHouse
        ,A.[BuildingNameFullPY]
        ,A.[BuildingArea]
        ,A.[DenyUpdateFloor]
        ,A.BuildingNameFirstPY
        ,A.CertNameFirstPY
        ,A.PropertyManagementFeeDesc
        ,A.NoPublicSale
        ,A.NoPublicRent
        ,
    stuff((select distinct '¡¢'+ItemName from [dbo].[EST_BuildingFloor] ep WITH(NOLOCK) LEFT join [dbo].[CFG_EnumItem] cf WITH(NOLOCK) on cf.[ItemID]=ep.PropertyUsage WHERE  cf.IsDelete=0 and ep.IsDelete=0 and ep.[BuildingID]=A.BuildingID
        for xml path('')),1,1,'')   as PropertyUsagesStr
        ,
    stuff((select distinct '¡¢'+EBF1.AirConditioningOpenTime from [dbo].[EST_BuildingFloor] EBF1 WITH(NOLOCK)  WHERE EBF1.IsDelete=0 and EBF1.[BuildingID]=A.BuildingID
        for xml path('')),1,1,'')   as AirConditioningOpenTimeStr
        ,
    stuff((select distinct '¡¢'+EBF2.AirFeeDesc from [dbo].[EST_BuildingFloor] EBF2 WITH(NOLOCK) WHERE EBF2.IsDelete=0 and EBF2.[BuildingID]=A.BuildingID
        for xml path('')),1,1,'')   as AirFeeDescStr
        ,
    stuff((select distinct '¡¢'+SCH.[SchoolName] from [dbo].[EDU_School] SCH WITH(NOLOCK) WHERE SCH.IsDelete=0 and SCH.[SchoolID] IN(
        SELECT ORMSCH.[SchoolID] FROM [dbo].[ORM_Building_School] ORMSCH WITH(NOLOCK) WHERE ORMSCH.[BuildingID]=A.BuildingID
        )
        for xml path('')),1,1,'')   as SchoolNameStr


FROM [dbo].[EST_Building] A WITH(NOLOCK)
    LEFT JOIN [dbo].[CFG_EnumItem] C WITH(NOLOCK) ON A.BuildingType=C.ItemID
    LEFT JOIN [dbo].[CFG_EnumItem] E WITH(NOLOCK) ON A.FloorHeightType=E.ItemID
    LEFT JOIN [dbo].[CFG_EnumItem] F WITH(NOLOCK) ON A.ArchitectureType=F.ItemID
    LEFT JOIN [dbo].[CFG_EnumItem] H WITH(NOLOCK) ON A.StairType=H.ItemID





    GO



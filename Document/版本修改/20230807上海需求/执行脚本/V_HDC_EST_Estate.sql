USE [hdc_max]
GO

/****** Object:  View [dbo].[V_HDC_EST_Estate]    Script Date: 2024/6/24 13:31:15 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO












-- V_HDC_EST_Estate –ﬁ∏ƒ ”Õº
ALTER VIEW [dbo].[V_HDC_EST_Estate]
AS

SELECT
    A.EstateID,
    B.EstateCode,
    A.CityID,
    E.CityName,
    A.DistrictID,
    D.DistrictName,
    A.GscopeID,
    G.GscopeName,
    A.ZoneID,
    F.ZoneName,
    A.[StreetID],
    ST.[StreetName],
    A.EstateType,
    A.EstateName,
    A.EstateNameFullPY,
    A.EstateNameFirstPY,
    A.EstateAlias,
    A.CertName,
    A.CertNameFullPY,
    A.CertNameFirstPY,
    A.PropertyRight,
    A.ArchitectureType,
    HeatingType=ISNULL(A.HeatingType,0),ArchitecturalStructure =ISNULL(A.ArchitecturalStructure ,0),--add by hhz 20171220
    A.DwellingType,  --add by yujf 2017-11-13
    A.BuildingArea,
    A.CertAddress,
    A.GeneralAddress,
    stuff((select distinct ','+Address FROM [dbo].[ORM_EstateAddress] OEA WITH(NOLOCK)
        INNER JOIN [dbo].[EST_EstateAddress] EEA WITH(NOLOCK)
        ON OEA.AddressID=EEA.AddressID
        WHERE OEA.EstateID=A.EstateID AND  OEA.IsDelete=0 and EEA.IsDelete=0
        for xml path('')),1,1,'') AS DetailAddress,
    A.Developer,
    A.DeveloperOther,
    A.PropertyCompany,
    A.PropertyCompanyTel,
    A.PropertyManagementFee,
    A.AdvertisingDesign,
    A.DecorationSituation,
    A.DesignCompany,
    A.LandscapeCompany,
    A.ConstructionCompany,
    A.ParkingProportion,
    A.ParkingSpace,
    A.ParkingFee,
    A.ParkingFeeDesc,
    A.LandNumber,
    A.GreeningRate,
    A.FloorRate,
    A.ContractNumber,
    A.HandoverDate,
    A.OpeningDate,
    A.LandUsage,
    A.LandApproveDate,
    A.CoverArea,
    A.PropertyRightYears,
    A.CompletedYear,
    A.Longitudes,
    A.Latitudes,
    A.PlanHouseNumber,
    A.BuildingNumber,
    A.PropertyNumber,
    A.AvgPrice,
    A.MinAvgPrice,
    A.MaxAvgPrice,
    A.MinArea,
    A.MaxArea,
    A.MainArea,
    A.MainTotalPrice,
    A.ArchitecturalStyle,
    A.IsHouseTypeImgLock,
    A.IsDynamicEstate,
    A.Elevator_UnitNumber,
    A.PreSaleLicense,
    A.RoomNoRule,
    A.SaleAddress,
    A.SaleTEL,
    A.DataSource,
    A.MarketLevel,
    A.ShowInWeb,
    A.IsPublic,
    A.IsLock,
    A.IsRecycleBin,
    A.IsDelete,
    A.CreateUserNo,
    A.CreateUserName,
    A.CreateTime,
    A.UpdateUserNo,
    A.UpdateUserName,
    A.UpdateTime,
    C.PANO,
    C.EstateDESC,
    C.AroundDESC,
    C.AroundTraffic,
    C.AroundFacilitie,
    C.EstateFeature,
    C.PlanFacilitie,
    C.ShoppingDesc,
    C.BankDesc,
    C.CateringDesc,
    C.MetroDesc,
    C.HotelDesc,
    C.Infrastructure,
    ISNULL(H.BuildingNum,0) AS BuildingNum,
    ISNULL(H.ImgNum,0) AS ImgNum,
    ISNULL(H.HouseNum,0) AS HouseNum,
    ISNULL(H.HouseTypeImgNum,0) AS HouseTypeImgNum,
    ISNULL(H.EstateNum,0) AS EstateNum,
    Sync_CCES=Sync.CCES,
    Sync_LianDong=Sync.LianDong,
    Sync_FangYouQuan=Sync.FangYouQuan,
    A.IsNewEstate,
    A.ProxyBeginTime,
    A.ProxyEndTime,
    A.ElectricityType,
    A.WaterType,
    A.[SaleCompany],
    A.[PropertyManagementFeeDesc],
    A.[ParentEstateID],
    A.[IsBigEstate],
    A.[GasType],
    A.[BusinessDistrictID],
    BD.[BusinessDistrictName],
    A.[IsEstateImgLock],
    A.[IsOnlyRent],
    A.[EstateWebName],
    A.[NoPublic],
    A.[ElevatorNumber]
        ,A.[OfficeDistrictID]
        ,[OfficeDistrictName]
        ,A.[OfficeZoneID]
        ,[OfficeZoneName]
        ,A.[ShopDistrictID]
        ,[ShopDistrictName]
        ,A.[ShopZoneID]
        ,A.FloorHeightType
        ,A.DistrictType
        ,[ShopZoneName]
        ,F.[DepartmentName]
        ,PAR.[EstateName] AS ParentEstateName
        ,PAR.[EstateAlias] AS ParentEstateAlias
        ,A.IsLuxurious
        ,stuff((select distinct ','+ItemName from [dbo].[EST_EstatePropertyUsage] ep WITH(NOLOCK) INNER join [dbo].[CFG_EnumItem] cf WITH(NOLOCK) on cf.[ItemID]=ep.PropertyUsage where   cf.IsDelete=0 and ep.EstateID=A.EstateID
    for xml path('')),1,1,'')   as PropertyUsagesStr,
    (select count(1) from [dbo].[ORM_Estate_School] os WITH(NOLOCK) where os.[EstateID]=A.EstateID) as SchoolCount
FROM [dbo].[EST_Estate] A WITH(NOLOCK)
    JOIN [dbo].[ORM_EstateID] B WITH(NOLOCK) ON A.EstateID=B.EstateID
    LEFT JOIN [dbo].[EST_Estate_AdditionInfo] C WITH(NOLOCK) ON A.EstateID=C.EstateID
    LEFT JOIN [dbo].[GEO_District] D WITH(NOLOCK) ON A.DistrictID=D.[DistrictID]
    LEFT JOIN [dbo].[GEO_City] E WITH(NOLOCK) ON A.CityID=E.CityID
    LEFT JOIN [dbo].[GEO_BusinessZone] F WITH(NOLOCK) ON A.ZoneID=F.ZoneID
    LEFT JOIN [dbo].[GEO_BusinessDistrict] BD WITH(NOLOCK) ON A.BusinessDistrictID=BD.[BusinessDistrictID]
    LEFT JOIN [dbo].[GEO_Gscope] G WITH(NOLOCK) ON A.GscopeID=G.GscopeID
    LEFT JOIN [dbo].[GEO_Street] ST WITH(NOLOCK) ON A.[StreetID]=ST.[StreetID]
    LEFT JOIN dbo.Est_EstateStatistics H WITH(NOLOCK) ON A.EstateID=H.EstateID
    LEFT JOIN [dbo].[CFG_DataSync] Sync WITH(NOLOCK) ON A.EstateID=Sync.EstateID --add by yujf 2018-06-07
    LEFT JOIN [dbo].[GEO_OfficeDistrict] OD WITH(NOLOCK) ON A.OfficeDistrictID=OD.OfficeDistrictID
    LEFT JOIN [dbo].[GEO_OfficeZone] OZ WITH(NOLOCK) ON A.OfficeZoneID=OZ.OfficeZoneID
    LEFT JOIN [dbo].[GEO_ShopDistrict] SD WITH(NOLOCK) ON A.ShopDistrictID=SD.ShopDistrictID
    LEFT JOIN [dbo].[GEO_ShopZone] SZ WITH(NOLOCK) ON A.ShopZoneID=SZ.ShopZoneID
    LEFT JOIN [dbo].[EST_Estate] PAR WITH(NOLOCK) ON PAR.EstateID=A.[ParentEstateID]











    GO



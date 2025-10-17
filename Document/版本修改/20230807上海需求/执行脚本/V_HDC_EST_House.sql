
GO

/****** Object:  View [dbo].[V_HDC_EST_House]    Script Date: 2023/10/19 16:22:30 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO




ALTER VIEW [dbo].[V_HDC_EST_House]
AS


SELECT H.[HouseID]
	  ,OH.HouseCode
	  ,OH.AplusID
	  ,E.EstateName
	  ,E.EstateCode
	  ,E.DistrictID
	  ,E.DistrictName
	  ,E.ZoneID
	  ,E.ZoneName
	  ,E.[BusinessDistrictID]
	  ,E.[BusinessDistrictName]
	  ,E.MarketLevel
	  ,B.BuildingName
      ,H.[EstateID]
      ,H.[BuildingID]
      ,H.[RoomNo]
      ,H.[UnitName]
      ,H.[SpecialRoomNo]
	  ,H.IsSpecialRoomNo
	  ,H.HouseRightName
      ,H.[IsNewHouse]
      ,H.[IsDuplexHouse]
      ,H.[PropertyUsage]
      ,H.[HouseTypeImgID]
      ,H.[ShareArea]
      ,H.[BuildingArea]
      ,H.[ActualArea]
      ,H.HouseType
      ,H.[Floor]
      ,H.[TotalFloor]
      ,H.[FloorName]
      ,H.[Direction]
      ,H.[RoomNumber]
      ,H.[HallNumber]
      ,H.[ToiletNumber]
      ,H.[BalconyNumber]
      ,H.[KitchenNumber]
      ,H.[Terrace]
      ,H.[Garden]
	  ,H.GardenNumber
      ,H.[Parking]
      ,H.[ParkingLocation]
      ,H.[DataSource]
      ,H.[IsLock]
      ,H.[IsRecycleBin]
      ,H.[IsDelete]
	  ,H.IsHouseTypeImgLinked
	  ,H.CreateUserNo
	  ,H.CreateUserName
      ,H.[CreateTime]
	  ,H.UpdateUserNo
	  ,H.UpdateUserName
      ,H.[UpdateTime]
	  ,H.IsPublicHouse
	  ,H.AreaNetRate
	  ,H.FloorHeight
	  ,H.FloorID
	,H.NoPublicSale
	,H.NoPublicRent
  FROM [dbo].[EST_House] H WITH(NOLOCK)
  JOIN [dbo].[ORM_HouseID] OH WITH(NOLOCK)
  ON H.HouseID=OH.HouseID
  JOIN [dbo].[EST_Building] B WITH(NOLOCK)
  ON B.[BuildingID]=H.BuildingID
  JOIN [dbo].[V_HDC_EST_Estate] E WITH(NOLOCK)
  ON H.EstateID=E.EstateID



GO



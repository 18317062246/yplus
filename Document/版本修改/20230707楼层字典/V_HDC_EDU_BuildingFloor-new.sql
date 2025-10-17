USE [HDC_MAX]
GO

/****** Object:  View [dbo].[V_HDC_EDU_BuildingFloor]    Script Date: 2023/7/11 16:07:19 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO


-- V_HDC_EDU_BuildingFloor –ﬁ∏ƒ ”Õº
ALTER VIEW [dbo].[V_HDC_EDU_BuildingFloor]
AS

SELECT   A.[FloorID]
      , A.[BuildingID]
      , A.[FloorName]
      , A.[MappingFloorID]
      , H.[ItemName]  as PropertyUsageStr
      , A.[PropertyUsage]
      , A.[RoomNoRule]
      , S.[ItemName]  as RoomNoRuleStr
      , A.[PropertyRightYears]
      , A.[ElectricityType]
      , A.[WaterType]
      , A.[PropertyManagementFeeDesc]
      , A.[ElevatorNumber]
      , A.[ElevatorRoomNumber]
      , A.[FloorHight]
      , A.[FloorArea]
      , A.[AirConditioningOpenTime]
      , A.[AirFeeDesc]
      , A.[FloorDESC]
      , A.[IsOnlyRent]
      , A.[NoPublic]
      , A.[IsDelete]
      , A.[CreateUserNo]
      , A.[CreateUserName]
      , A.[CreateTime]
      , A.[UpdateUserNo]
      , A.[UpdateUserName]
      , A.[UpdateTime]
	  , A.EstateBusinessType
	  , A.AirFeeType
	  , K.[ItemName] as EstateBusinessTypeStr
	  , F.[SearchFloor] as [SearchFloor]
	  , F.[Sequence] as [Sequence]
  FROM [dbo].[EST_BuildingFloor] A WITH(NOLOCK)
  
LEFT JOIN [dbo].[CFG_EnumItem] H WITH(NOLOCK) ON A.PropertyUsage=H.ItemID
LEFT JOIN [dbo].[CFG_EnumItem] S  WITH(NOLOCK) ON A.[RoomNoRule]=S.ItemID 
LEFT JOIN [dbo].[CFG_EnumItem] K  WITH(NOLOCK) ON A.EstateBusinessType=K.ItemID
LEFT JOIN [dbo].[EST_MappingFloor] F WITH(NOLOCK) ON F.[MappingFloorID]=A.[MappingFloorID]

GO




GO

/****** Object:  View [dbo].[V_HDC_GEO_BusinessZone]    Script Date: 2023/10/17 16:30:03 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO


ALTER VIEW [dbo].[V_HDC_GEO_BusinessZone]
AS

SELECT
    ZoneID, ZoneName,
    A. [FullPY] ,A.[FirstPY], --add by hhz20171220
    A.CityID,C.CityName, A.BusinessDistrictID,B.BusinessDistrictName,
    B.BusinessDistrictName AS DistrictName, A.[MapPoints], A.[DepartmentName],
    A.[Sequence],A.IsDelete, A.CreateTime, A.UpdateTime
FROM [dbo].[GEO_BusinessZone] A WITH(NOLOCK)
    JOIN [dbo].[GEO_BusinessDistrict] B WITH(NOLOCK) ON A.BusinessDistrictID=B.BusinessDistrictID
    JOIN [dbo].[GEO_City] C WITH(NOLOCK) ON B.CityID=C.CityID

    GO




GO

/****** Object:  View [dbo].[V_HDC_GEO_Gscope]    Script Date: 2023/10/17 16:30:16 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO



ALTER VIEW [dbo].[V_HDC_GEO_Gscope]
AS
SELECT
    GscopeID, A.DistrictID,B.DistrictName, GscopeName, A.FullPY, A.FirstPY, A.Longitudes,
    A.Latitudes, A.[Sequence],A.ShowInWeb, A.IsDelete, A.CreateTime, A.UpdateTime,A.[MapPoints]
FROM [dbo].[GEO_Gscope] A WITH(NOLOCK)
    JOIN [dbo].[GEO_District] B WITH(NOLOCK) ON A.DistrictID=B.DistrictID

    GO



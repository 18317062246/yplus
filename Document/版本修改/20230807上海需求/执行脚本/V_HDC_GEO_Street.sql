
GO

/****** Object:  View [dbo].[V_HDC_GEO_Street]    Script Date: 2023/10/17 16:30:30 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO


ALTER VIEW [dbo].[V_HDC_GEO_Street] 
AS
SELECT
    S.StreetID,
    S.CityID,
    D.DistrictID,
    D.DistrictName,
    S.StreetName,
    S.StreetNameFullPY,
    S.Sequence,
    S.MapPoints,
    S.CreateUserNo,
    S.CreateUserName,
    S.UpdateUserNo,
    S.UpdateUserName,
    S.CreateTime,
    S.UpdateTime,
    S.IsDelete
FROM [dbo].[GEO_Street] S WITH(NOLOCK)
    LEFT JOIN [dbo].[GEO_District] D WITH(NOLOCK) on S.DistrictID = D.DistrictID
WHERE S.IsDelete = 0

    GO



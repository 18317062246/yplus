
GO

/****** Object:  UserDefinedFunction [dbo].[GetDistance]    Script Date: 2023/8/16 10:31:16 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO


/*
-- 查询示例
select * from (
    SELECT
        *,
        dbo.GetDistance(121.463439, 31.175069, LONGITUDE, LATITUDE) AS geo
    FROM sales.T_HM_AREA_GEOMETRY WITH(NOLOCK)
) t
where t.geo < cast(5 as decimal(18,10))
order by t.geo asc
*/
CREATE FUNCTION [dbo].[GetDistance]
(
    @GPSLng DECIMAL(18,10),  -- 某一点的经度
    @GPSLat DECIMAL(18,10),  -- 某一点的纬度
    @Lng  DECIMAL(18,10),    -- 数据库中经度
    @Lat DECIMAL(18,10)      -- 数据库中纬度
)
RETURNS DECIMAL(18,10)
AS
BEGIN
   DECLARE @result DECIMAL(18,10)
   -- 6371.004是指地球半径
   -- 计算公式 可查球面弧长计算公式的详细解释
   -- 根据弧长计算公式　l （弧长）=r（半径）x n（圆心角 /180x π（圆周率）
   SELECT @result=6371.004*ACOS(SIN(@GPSLat/180*PI())*SIN(@Lat/180*PI())+COS(@GPSLat/180*PI())*COS(@Lat/180*PI())*COS((@GPSLng-@Lng)/180*PI()))
   RETURN @result
END

GO



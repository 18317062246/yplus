
GO

/****** Object:  StoredProcedure [dbo].[SP_HDC_EDIT_GEO_MapPoints]    Script Date: 2023/10/17 16:27:48 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO




ALTER PROC [dbo].[SP_HDC_EDIT_GEO_MapPoints]
	@OperationType VARCHAR(50)=NULL,    --ADD:新增  UPDATE:修改  DELETE：删除
	@ZoneID [int] NULL,--片区ID
	@GscopeID [int] NULL,--板块ID
	@StreetID [int] NULL,--街道ID
	@MapPoints nvarchar(max) NULL --MapPoints 经度,纬度;经度,纬度;
AS
BEGIN
	 IF @OperationType='ADD'  --新增
BEGIN
		--片区操作
		IF @ZoneID IS NOT NULL AND @ZoneID>0 AND @MapPoints IS NOT NULL AND LEN(@MapPoints)>0
BEGIN
DELETE FROM [dbo].[GEO_MapPoints] WHERE [ZoneID]=@ZoneID
UPDATE [dbo].[GEO_BusinessZone] SET [MapPoints]=@MapPoints WHERE  [ZoneID]=@ZoneID
INSERT [dbo].[GEO_MapPoints]([ZoneID],[Longitudes],[Latitudes])
SELECT @ZoneID,CONVERT(FLOAT,LEFT(ITEMS,CHARINDEX(',',ITEMS)-1)),
       CONVERT(FLOAT,RIGHT(ITEMS,LEN(ITEMS)-CHARINDEX(',',ITEMS))) FROM dbo.F_Split(@MapPoints,';')
END
		--板块操作
		IF @GscopeID IS NOT NULL AND @GscopeID>0 AND @MapPoints IS NOT NULL AND LEN(@MapPoints)>0
BEGIN
DELETE FROM [dbo].[GEO_MapPoints] WHERE GscopeID=@GscopeID
UPDATE [dbo].[GEO_Gscope] SET [MapPoints]=@MapPoints WHERE GscopeID=@GscopeID
INSERT [dbo].[GEO_MapPoints](GscopeID,[Longitudes],[Latitudes])
SELECT @GscopeID,CONVERT(FLOAT,LEFT(ITEMS,CHARINDEX(',',ITEMS)-1)),
       CONVERT(FLOAT,RIGHT(ITEMS,LEN(ITEMS)-CHARINDEX(',',ITEMS))) FROM dbo.F_Split(@MapPoints,';')
END
		--街道操作
		IF @StreetID IS NOT NULL AND @StreetID>0 AND @MapPoints IS NOT NULL AND LEN(@MapPoints)>0
BEGIN
DELETE FROM [dbo].[GEO_MapPoints] WHERE StreetID=@StreetID
UPDATE [dbo].[GEO_Street] SET [MapPoints]=@MapPoints WHERE  StreetID=@StreetID
INSERT [dbo].[GEO_MapPoints]([StreetID],[Longitudes],[Latitudes])
SELECT @StreetID,CONVERT(FLOAT,LEFT(ITEMS,CHARINDEX(',',ITEMS)-1)),
       CONVERT(FLOAT,RIGHT(ITEMS,LEN(ITEMS)-CHARINDEX(',',ITEMS))) FROM dbo.F_Split(@MapPoints,';')
END

END
END















GO



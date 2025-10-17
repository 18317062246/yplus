
GO

/****** Object:  StoredProcedure [dbo].[SP_HDC_EDIT_GEO_BusinessZone]    Script Date: 2023/10/17 16:27:26 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO























ALTER PROC [dbo].[SP_HDC_EDIT_GEO_BusinessZone]
@OperationType VARCHAR(50)=NULL,    --ADD:新增  UPDATE:修改  DELETE：删除
@ZoneIDs [dbo].[TYPE_TABLE_intID] READONLY, 
@ZoneName NVARCHAR(50)=NULL, 
@FullPY VARCHAR(200)=NULL,  --add by hhz 20171215
@FirstPY VARCHAR(50)=NULL,   --add by hhz 20171215
@CityID INT=NULL, 
@BusinessDistrictID INT=NULL,
@Sequence INT=NULL,
@UserName NVARCHAR(50)=NULL, 
@MapPoints NVARCHAR(max)=NULL, 
@UserNo VARCHAR(50)=NULL
AS
BEGIN
	IF @OperationType='ADD'  --新增
BEGIN
BEGIN TRAN
INSERT INTO [dbo].[GEO_BusinessZone]
			(ZoneName, FullPY,FirstPY, CityID, BusinessDistrictID,[Sequence],MapPoints, IsDelete, CreateTime, UpdateTime,
			[CreateUserNo],[CreateUserName],[UpdateUserNo],[UpdateUserName]
			)
			VALUES
			(
			@ZoneName, @FullPY,@FirstPY, @CityID, @BusinessDistrictID,@Sequence,@MapPoints,0, GETDATE(), GETDATE(),
			@UserNo,@UserName,@UserNo,@UserName
			)


			DECLARE @ZoneID INT
			SET @ZoneID=(SELECT SCOPE_IDENTITY())

			INSERT INTO [dbo].[ORM_BusinessZoneID]
			(ZoneID, AplusZoneKeyID, AplusZoneID)
SELECT @ZoneID,NEWID(),
       (SELECT ISNULL(MAX([AplusZoneID]),0)+1 FROM  [dbo].[ORM_BusinessZoneID])


    EXEC [dbo].[SP_HDC_EDIT_GEO_MapPoints]
    @OperationType = 'ADD',
    @ZoneID = @ZoneID,
    @GscopeID = 0,
    @StreetID = 0,
    @MapPoints = @MapPoints
    COMMIT TRAN

END


	IF @OperationType='UPDATE' AND (SELECT COUNT(*) FROM @ZoneIDs)=1 --修改
BEGIN
UPDATE A
SET
    ZoneName=@ZoneName,
    FullPY=@FullPY,
    FirstPY=@FirstPY,
    CityID=@CityID,
    BusinessDistrictID=@BusinessDistrictID,
    [Sequence]=@Sequence,
    MapPoints=@MapPoints,
    UpdateTime=GETDATE(),
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName
FROM
    [dbo].[GEO_BusinessZone] A
    JOIN @ZoneIDs B ON A.ZoneID=B.ID

-- 住宅片区更换上级，楼盘也需要更新
UPDATE A SET A.[BusinessDistrictID]=B.[BusinessDistrictID],A.Updatetime=GETDATE()
    FROM [dbo].[EST_Estate] A WITH(NOLOCK)
    INNER JOIN [dbo].[GEO_BusinessZone] B WITH(NOLOCK)
ON A.[ZoneID]=B.[ZoneID]
WHERE A.[BusinessDistrictID]<>B.[BusinessDistrictID]


DECLARE @UpdateZoneID int
			SET @UpdateZoneID=(SELECT TOP 1 ID FROM @ZoneIDs)
			EXEC [dbo].[SP_HDC_EDIT_GEO_MapPoints]
               @OperationType = 'ADD',
               @ZoneID = @UpdateZoneID,
			   @GscopeID = 0,
			   @StreetID = 0,
               @MapPoints = @MapPoints
END

	IF @OperationType='DELETE' AND (SELECT COUNT(*) FROM @ZoneIDs)>0 --删除
BEGIN
UPDATE A
SET
    [IsDelete]=1,
    UpdateTime=GETDATE(),
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName
FROM
    [dbo].[GEO_BusinessZone] A
    JOIN @ZoneIDs B
ON A.ZoneID=B.ID
END
END






















GO



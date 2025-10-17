
GO

/****** Object:  StoredProcedure [dbo].[SP_HDC_EDIT_GEO_Gscope]    Script Date: 2023/10/17 16:27:38 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO





















ALTER PROC [dbo].[SP_HDC_EDIT_GEO_Gscope]
@OperationType VARCHAR(50)=NULL,    --ADD:新增  UPDATE:修改  DELETE：删除
@GscopeIDs [dbo].[TYPE_TABLE_intID] READONLY,
@DistrictID INT=NULL, 
@GscopeName NVARCHAR(50)=NULL,
@FullPY VARCHAR(200)=NULL,
@FirstPY VARCHAR(50)=NULL,
@Longitudes FLOAT=NULL,
@Latitudes FLOAT=NULL,
@Sequence INT=NULL,
@ShowInWeb BIT=NULL,
@UserName NVARCHAR(50)=NULL,
@UserNo VARCHAR(50)=NULL
AS
BEGIN
	IF @OperationType='ADD' --新增
BEGIN
BEGIN TRAN



INSERT INTO [dbo].[GEO_Gscope]
			(DistrictID, GscopeName, FullPY, FirstPY, Longitudes, 
			Latitudes,[Sequence],ShowInWeb, IsDelete, CreateTime, UpdateTime,
			[CreateUserNo],[CreateUserName],[UpdateUserNo],[UpdateUserName])
			VALUES
			(
			@DistrictID, @GscopeName,[dbo].[F_GetFullPY](@GscopeName),[dbo].[F_GetPYSX](@GscopeName), 
			@Longitudes, 
			@Latitudes,@Sequence,@ShowInWeb, 0, GETDATE(), GETDATE(),
			@UserNo,@UserName,@UserNo,@UserName
			)

			DECLARE @GscopeID INT
			SET @GscopeID=(SELECT SCOPE_IDENTITY())
			
			INSERT INTO [dbo].[ORM_GscopeID]
			(GscopeID, AplusGscopeKeyID, AplusGscopeID)
SELECT @GscopeID,NEWID(),
       (SELECT ISNULL(MAX([AplusGscopeID]),0)+1 FROM  [dbo].[ORM_GscopeID])

SELECT @GscopeID


    COMMIT TRAN

END


	IF @OperationType='UPDATE' AND (SELECT COUNT(*) FROM @GscopeIDs)=1 --修改
BEGIN
UPDATE A SET
             DistrictID=@DistrictID,
             GscopeName=@GscopeName,
             FullPY=[dbo].[F_GetFullPY](@GscopeName),
    FirstPY=[dbo].[F_GetPYSX](@GscopeName),
    Longitudes=@Longitudes,
    Latitudes=@Latitudes,
    [Sequence]=@Sequence,
    ShowInWeb=@ShowInWeb,
    UpdateTime=GETDATE(),
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName
FROM [dbo].[GEO_Gscope] A
    JOIN @GscopeIDs B ON A.GscopeID=B.ID

-- 如果板块换了上级，对应楼盘也需要更新
UPDATE A SET A.DistrictID=B.[DistrictID],A.Updatetime=GETDATE()
    FROM [dbo].[EST_Estate] A WITH(NOLOCK)
    INNER JOIN [dbo].[GEO_Gscope] B WITH(NOLOCK)
ON A.[GscopeID]=B.[GscopeID]
WHERE A.[DistrictID]<>B.[DistrictID]

-- 如果板块换了上级，对应地铁站也需要更新
UPDATE A SET A.DistrictID=B.[DistrictID],A.Updatetime=GETDATE()
    FROM [dbo].[TFC_Station] A WITH(NOLOCK)
    INNER JOIN [dbo].[GEO_Gscope] B WITH(NOLOCK)
ON A.[GscopeID]=B.[GscopeID]
WHERE A.[DistrictID]<>B.[DistrictID]

END

	IF @OperationType='DELETE' AND (SELECT COUNT(*) FROM @GscopeIDs)>0 --删除
BEGIN
UPDATE A
SET
    [IsDelete]=1,
    UpdateTime=GETDATE(),
    UpdateUserNo=@UserNo,
    UpdateUserName=@UserName
FROM
    [dbo].[GEO_Gscope] A
    JOIN @GscopeIDs B ON A.GscopeID=B.ID
END
END




















GO




GO

/****** Object:  Table [dbo].[GEO_MapPoints]    Script Date: 2023/8/16 10:30:44 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[GEO_MapPoints](
	[ID] [int] IDENTITY(1,1) NOT NULL,
	[ZoneID] [int] NULL DEFAULT ((0)),
	[GscopeID] [int] NULL DEFAULT ((0)),
	[StreetID] [int] NULL DEFAULT ((0)),
	[Longitudes] [float] NULL DEFAULT ((0)),
	[Latitudes] [float] NULL DEFAULT ((0)),
 CONSTRAINT [PK_GEO_MapPoints] PRIMARY KEY CLUSTERED 
(
	[ID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'片区ID' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'GEO_MapPoints', @level2type=N'COLUMN',@level2name=N'ZoneID'
GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'板块ID' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'GEO_MapPoints', @level2type=N'COLUMN',@level2name=N'GscopeID'
GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'街道ID' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'GEO_MapPoints', @level2type=N'COLUMN',@level2name=N'StreetID'
GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'经度' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'GEO_MapPoints', @level2type=N'COLUMN',@level2name=N'Longitudes'
GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'纬度' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'GEO_MapPoints', @level2type=N'COLUMN',@level2name=N'Latitudes'
GO



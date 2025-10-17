
GO

/****** Object:  Table [dbo].[EST_EstatePropertyRight]    Script Date: 2023/8/16 10:47:25 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[EST_EstatePropertyRight](
	[EstateID] [int] NOT NULL,
	[PropertyRight] [int] NOT NULL,
 CONSTRAINT [PK_EST_EstatePropertyRight] PRIMARY KEY CLUSTERED 
(
	[EstateID] ASC,
	[PropertyRight] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO



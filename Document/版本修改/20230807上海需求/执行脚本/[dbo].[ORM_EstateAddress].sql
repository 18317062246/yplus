
GO

/****** Object:  Table [dbo].[ORM_EstateAddress]    Script Date: 2023/8/16 10:46:13 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[ORM_EstateAddress](
	[ID] [int] IDENTITY(1,1) NOT NULL,
	[EstateID] [int] NOT NULL,
	[ParentEstateID] [int] NULL CONSTRAINT [DF_ORM_EstateAddress_ParentEstateID]  DEFAULT ((0)),
	[AddressID] [int] NOT NULL,
	[IsDelete] [bit] NULL DEFAULT ((0)),
	[CreateTime] [datetime] NULL DEFAULT (getdate()),
	[UpdateTime] [datetime] NULL DEFAULT (getdate()),
 CONSTRAINT [PK_ORM_EstateAddress] PRIMARY KEY CLUSTERED 
(
	[ID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO




GO

/****** Object:  Table [dbo].[EST_EstateAddress]    Script Date: 2023/10/17 16:02:34 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[EST_EstateAddress](
    [AddressID] [int] IDENTITY(1,1) NOT NULL,
    [Address] [nvarchar](200) NULL,
    [IsDelete] [bit] NULL DEFAULT ((0)),
    [CreateTime] [datetime] NULL DEFAULT (getdate()),
    [UpdateTime] [datetime] NULL DEFAULT (getdate()),
    CONSTRAINT [PK_EST_EstateAddress] PRIMARY KEY CLUSTERED
(
[AddressID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
    ) ON [PRIMARY]

    GO



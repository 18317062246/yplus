--新增街道表
CREATE TABLE [dbo].[GEO_Street](
	[StreetID] [int] IDENTITY(1,1) NOT NULL,
	[StreetCode] [nvarchar] (20) NOT NULL,
	[CityID] [int] NOT NULL,
	[DistrictID] [int] NOT NULL,
	[StreetName] [nvarchar] (200) NOT NULL,
	[StreetNameFullPY] [nvarchar](300) NOT NULL,
	[Sequence] [int] NULL DEFAULT ((0)),
	[Longitudes] [float] NULL,
	[Latitudes] [float] NULL,
	[IsDelete] [bit] NULL DEFAULT ((0)),
	[CreateUserNo] [varchar](50) NULL,
	[CreateUserName] [nvarchar](50) NULL,ORM_Building_Street
    [CreateTime] [datetime] NULL,
	[UpdateUserNo] [varchar](50) NULL,
	[UpdateUserName] [nvarchar](50) NULL,
	[UpdateTime] [datetime] NULL,
 CONSTRAINT [PK_GEO_Street] PRIMARY KEY CLUSTERED 
(
	[StreetID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO

-- 新增楼盘栋座和街道关系表
CREATE TABLE [dbo].[ORM_Building_Street](
	[ID] [int] IDENTITY(1,1) NOT NULL,
	[EstateID] [int] NOT NULL,
	[BuildingID] [bigint] NOT NULL,
	[StreetID] [int] NOT NULL,
	[StreetNoFrom] [nvarchar](50) NOT NULL,
	[StreetNoTo] [nvarchar](50) NOT NULL,
	[StreetNoNumFrom] [int] NOT NULL,
	[StreetNoNumTo] [int] NOT NULL,
	[StreetNoIsOddOrEvenNum] [int]  NULL,
	[IsPrimary] [bit] NULL DEFAULT ((0)),
	[Sequence] [int] NULL DEFAULT ((0)),
	[IsDelete] [bit] NULL DEFAULT ((0)),
	[CreateTime] [datetime] NULL,
	[UpdateTime] [datetime] NULL,
 CONSTRAINT [PK_ORM_Building_Street] PRIMARY KEY CLUSTERED 
(
	[ID] ASC,
	[BuildingID] ASC,
	[StreetID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'街道号从' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'ORM_Building_Street', @level2type=N'COLUMN',@level2name=N'StreetNoFrom'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'街道号到' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'ORM_Building_Street', @level2type=N'COLUMN',@level2name=N'StreetNoTo'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'街道号（数字）从' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'ORM_Building_Street', @level2type=N'COLUMN',@level2name=N'StreetNoNumFrom'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'街道号（数字）到' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'ORM_Building_Street', @level2type=N'COLUMN',@level2name=N'StreetNoNumTo'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'街道号奇偶' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'ORM_Building_Street', @level2type=N'COLUMN',@level2name=N'StreetNoIsOddOrEvenNum'
GO

-- 新增栋座楼层表
CREATE TABLE [dbo].[EST_BuildingFloor](
	[FloorID] [int] IDENTITY(1,1) NOT NULL,
	[BuildingID] [bigint] NOT NULL,
	[FloorName] [nvarchar] (20)  NULL,
	[MappingFloorID] [bigint] NOT NULL,
	[PropertyUsage] [int]  NULL,
	[RoomNoRule][int]  NULL,
	[PropertyRightYears] [int]  NULL,
	[ElectricityType]  [nvarchar] (10)  NULL,
	[WaterType]  [nvarchar] (10)  NULL,
	[PropertyManagementFeeDesc] [nvarchar] (50)  NULL,
	[ElevatorNumber] [int]  NULL,
	[ElevatorRoomNumber] [int]  NULL,
	[FloorHight] [decimal](18, 2)  NULL DEFAULT ((0)),
	[FloorArea] decimal(18,2)  NULL DEFAULT ((0)),
	[AirConditioningOpenTime] [nvarchar](100)  NULL,
	[AirFeeDesc] [nvarchar](100)  NULL,
	[FloorDESC] [nvarchar](100)  NULL,
	[IsOnlyRent] [bit] NULL DEFAULT ((0)),
	[NoPublic] [bit] NULL DEFAULT ((0)),
	[IsDelete] [bit] NULL DEFAULT ((0)),
	[CreateUserNo] [varchar](50) NULL,
	[CreateUserName] [nvarchar](50) NULL,
	[CreateTime] [datetime] NULL,
	[UpdateUserNo] [varchar](50) NULL,
	[UpdateUserName] [nvarchar](50) NULL,
	[UpdateTime] [datetime] NULL,
 CONSTRAINT [PK_EST_BuildingFloor] PRIMARY KEY CLUSTERED 
(
	[FloorID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'栋座ID' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'BuildingID'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'楼层名称' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'FloorName'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'MappingFloorID' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'Est_BuildingFloor', @level2type=N'COLUMN',@level2name=N'MappingFloorID'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'层高' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'FloorHight'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'楼层面积' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'FloorArea'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'物业用途' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'PropertyUsage'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'房号规则' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'RoomNoRule'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'产权年限' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'PropertyRightYears'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'用电类型' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'ElectricityType'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'用水类型' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'WaterType'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'物业管理费' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'PropertyManagementFeeDesc'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'梯数' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'ElevatorNumber'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'梯户数' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'ElevatorRoomNumber'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调开放时间' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'AirConditioningOpenTime'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调费' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'AirFeeDesc'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'楼层描述' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'FloorDESC'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'只租不售' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'IsOnlyRent'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'禁止放盘' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'NoPublic'
GO


-- 新增楼层字典表
CREATE TABLE [dbo].[EST_MappingFloor](
	[MappingFloorID] [bigint] IDENTITY(1,1) NOT NULL,
	[MappingFloorCode] [varchar](36)  NULL,
	[FloorName] [nvarchar](20) NULL,
	[SearchFloor] [nvarchar](20) NULL,
	[IsDelete] [bit] NULL DEFAULT ((0)),
	[CreateUserNo] [varchar](50) NULL,
	[CreateUserName] [nvarchar](50) NULL,
	[CreateTime] [datetime] NULL,
	[UpdateUserNo] [varchar](50) NULL,
	[UpdateUserName] [nvarchar](50) NULL,
	[UpdateTime] [datetime] NULL,
 CONSTRAINT [PK_EST_MappingFloor] PRIMARY KEY CLUSTERED 
(
	[MappingFloorID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'楼层名称' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_MappingFloor', @level2type=N'COLUMN',@level2name=N'FloorName'
GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'检索楼层' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_MappingFloor', @level2type=N'COLUMN',@level2name=N'SearchFloor'
GO






--楼盘表附加工商写字楼信息
-- 新增楼层表
CREATE TABLE [dbo].[EST_EstateUplinkInfo](
	[EstateID] [int]  NOT NULL,
	[TotalFloors] [int] NULL,
	[LowestMappingFloorID] [int] NULL,
	[HighestMappingFloorID] [int] NULL,
	[PropertyLevel] [nvarchar](20)  NULL,
	[BusinessFloorAll] [int] NULL,
    [FloorHight] [decimal](18, 2) NULL  DEFAULT ((0)),
	[FloorArea] [decimal](18, 2) NULL  DEFAULT ((0)),
	[AreaNetRate] [decimal](18, 2) NULL  DEFAULT ((0)),
	[Layout] [nvarchar](300)  NULL,
	[WallOut] [nvarchar](300)  NULL,
	[ElevatorBrand] [nvarchar](100)  NULL,
	[AirConditioning] [nvarchar](100)  NULL,
	[AirFeeDesc] [nvarchar](100)  NULL,
	[Network] [nvarchar](100)  NULL,
	[IsRegisterCompany] [bit] NULL DEFAULT ((0)),
	[WellKnownCompany] [ntext] NULL,
	[Communication] [nvarchar](100)  NULL,
	[SecuritySystems] [nvarchar](100)  NULL,
	[AirConditioningType] [int] NULL,
	[AirFeeType] [nvarchar](100)  NULL,
	[AirConditioningOpenTime] [nvarchar](100)  NULL,
 CONSTRAINT [PK_EST_EstateUplinkInfo] PRIMARY KEY CLUSTERED 
(
	[EstateID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'总层' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'TotalFloors'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'最低楼层' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'LowestMappingFloorID'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'最高楼层' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'HighestMappingFloorID'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'物业等级' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'PropertyLevel'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'商业总层' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'BusinessFloorAll'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'标准层高' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'FloorHight'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'标准层面积' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'FloorArea'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'实用率' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'AreaNetRate'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'大厦布局' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'Layout'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'外墙' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'WallOut'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'电梯品牌' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'ElevatorBrand'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调系统' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirConditioning'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调费' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirFeeDesc'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'网络' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'Network'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'可注册公司' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'IsRegisterCompany'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'知名公司' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'WellKnownCompany'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'安防系统' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'SecuritySystems'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调类型' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirConditioningType'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调计费方式' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirFeeType'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调开放时间' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirConditioningOpenTime'
GO


-- 门店表增加字段
--门店名称全拼
ALTER TABLE [dbo].[BIZ_Store] ADD StoreNameFullPY [nvarchar](100)  NULL


-- 楼盘表增加字段
--销售公司
ALTER TABLE [dbo].[EST_Estate] ADD SaleCompany  [nvarchar](100)  NULL

--管理费（文本）
ALTER TABLE [dbo].[EST_Estate] ADD PropertyManagementFeeDesc [nvarchar](100)  NULL

--楼盘附加信息表增加字段
ALTER TABLE [dbo].[EST_Estate_AdditionInfo] ADD ShoppingDesc [nvarchar](max)  NULL
ALTER TABLE [dbo].[EST_Estate_AdditionInfo] ADD BankDesc [nvarchar](max)  NULL
ALTER TABLE [dbo].[EST_Estate_AdditionInfo] ADD CateringDesc [nvarchar](max)  NULL
ALTER TABLE [dbo].[EST_Estate_AdditionInfo] ADD MetroDesc [nvarchar](max)  NULL
ALTER TABLE [dbo].[EST_Estate_AdditionInfo] ADD HotelDesc [nvarchar](max)  NULL
ALTER TABLE [dbo].[EST_Estate_AdditionInfo] ADD Infrastructure [nvarchar](max)  NULL



--栋座表增加字段
ALTER TABLE [dbo].[EST_Building] ADD BuildingNameFullPY [varchar](100)  NULL
ALTER TABLE [dbo].[EST_Building] ADD BuildingNameFirstPY [varchar](50) NULL
ALTER TABLE [dbo].[EST_Building] ADD CertNameFirstPY [varchar](50) NULL
ALTER TABLE [dbo].[EST_Building] ADD BuildingArea [int] NULL DEFAULT ((0))
ALTER TABLE [dbo].[EST_Building] ADD PropertyManagementFeeDesc [nvarchar](100)  NULL

--楼盘表附加工商写字楼信息
-- 新增楼层表
CREATE TABLE [dbo].[EST_BuildingUplinkInfo](
	[BuildingID] [bigint]  NOT NULL,
	[LowestMappingFloorID] [int] NULL,
	[HighestMappingFloorID] [int] NULL,
	[PropertyLevel] [nvarchar](20)  NULL,
    [FloorHight] [decimal](18, 2) NULL  DEFAULT ((0)),
	[FloorArea] [decimal](18, 2) NULL  DEFAULT ((0)),
	[AreaNetRate] [decimal](18, 2) NULL  DEFAULT ((0)),
	[Layout] [nvarchar](300)  NULL,
	[WallOut] [nvarchar](300)  NULL,
	[ElevatorBrand] [nvarchar](100)  NULL,
	[AirConditioning] [nvarchar](100)  NULL,
	[AirFeeDesc] [nvarchar](100)  NULL,
	[Network] [nvarchar](100)  NULL,
	[IsRegisterCompany] [bit] NULL DEFAULT ((0)),
	[WellKnownCompany] [ntext] NULL,
	[RegisterAddress] [nvarchar](100)  NULL,
	[ElevatorTotal] [nvarchar](100)  NULL,
	[Parking] [nvarchar](100)  NULL,
	[Developer] [nvarchar](100)  NULL,
	[PropertyCompany] [nvarchar](100)  NULL,
	[Address] [nvarchar](150)  NULL,
	[ParkingFee] [nvarchar](100)  NULL,
	[Infrastructure] [nvarchar](100)  NULL,
	[SupportingFacilities] [nvarchar](400)  NULL,
	[SecuritySystems] [nvarchar](100)  NULL,
	[PropertyCompanyTel] [nvarchar](100)  NULL,
	[SaleCompany] [nvarchar](100)  NULL,
	[SaleTEL] [nvarchar](50)  NULL,
	[AirConditioningType] [int] NULL,
	[AirFeeType] [nvarchar](100)  NULL,
	[AirConditioningOpenTime] [nvarchar](100)  NULL,
	
 CONSTRAINT [PK_EST_BuildingUplinkInfo] PRIMARY KEY CLUSTERED 
(
	[BuildingID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'最低楼层' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'LowestMappingFloorID'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'最高楼层' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'HighestMappingFloorID'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'物业等级' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'PropertyLevel'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'标准层高' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'FloorHight'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'标准层面积' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'FloorArea'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'实用率' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'AreaNetRate'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'大厦布局' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'Layout'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'外墙' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'WallOut'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'电梯品牌' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'ElevatorBrand'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调系统' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirConditioning'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调费' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirFeeDesc'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'网络' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'Network'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'可注册公司' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'IsRegisterCompany'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'知名公司' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'WellKnownCompany'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'注册地址' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'RegisterAddress'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'电梯总数量' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'ElevatorTotal'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'停车位' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'Parking'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'房企名称' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'Developer'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'物业公司' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'PropertyCompany'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'地址' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'Address'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'停车费' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'ParkingFee'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'基础设施' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'Infrastructure'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'配套设施' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'SupportingFacilities'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'安防系统' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'SecuritySystems'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'物业电话' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'PropertyCompanyTel'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'销售公司' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'SaleCompany'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'销售电话' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'SaleTEL'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调类型' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirConditioningType'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调计费方式' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirFeeType'
GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调开放时间' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingUplinkInfo', @level2type=N'COLUMN',@level2name=N'AirConditioningOpenTime'
GO


																																					
--新增楼盘物业用途表（一个楼盘多个物业用途）
CREATE TABLE [dbo].[EST_EstatePropertyUsage](
	[EstateID] [int]  NOT NULL,
	[PropertyUsage] [int]  NOT NULL,
	
 CONSTRAINT [PK_EST_EstatePropertyUsage] PRIMARY KEY CLUSTERED 
(
	[EstateID] ASC,
	[PropertyUsage] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO		

																																					
--新增楼盘物业用途表（一个楼盘多个物业用途）
CREATE TABLE [dbo].[EST_BuildingPropertyUsage](
	[BuildingID] [bigint]  NOT NULL,
	[PropertyUsage] [int]  NOT NULL,
	
 CONSTRAINT [PK_EST_BuildingPropertyUsage] PRIMARY KEY CLUSTERED 
(
	[BuildingID] ASC,
	[PropertyUsage] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO			



-----------2022-02-14 新增


-- 楼盘表增加字段
--父楼盘ID
ALTER TABLE [dbo].[EST_Estate] ADD ParentEstateID  INT  NULL  DEFAULT ((0))  

-- 是否大楼盘
ALTER TABLE [dbo].[EST_Estate] ADD IsBigEstate  BIT NULL DEFAULT ((0))

--燃气类型
ALTER TABLE [dbo].[EST_Estate] ADD GasType  NVARCHAR(10) NULL 


-- 重新创建以下2个表 
[EST_BuildingUplinkInfo]	[EST_EstateUplinkInfo]	

--业务行政区ID
ALTER TABLE [dbo].[EST_Estate] ADD [BusinessDistrictID] INT  NULL  DEFAULT ((0))  


-- 重新创建以下2个表 
[EST_BuildingUplinkInfo]	[EST_EstateUplinkInfo]	

--重新创建楼层表
	
[dbo].[EST_BuildingFloor]


-- 创建A+业务行政区
CREATE TABLE [dbo].[GEO_BusinessDistrict](
	[BusinessDistrictID] [int] IDENTITY(1,1) NOT NULL,
	[CityID] [int] NOT NULL,
	[BusinessDistrictName] [nvarchar](50) NULL,
	[FullPY] [varchar](200) NULL,
	[FirstPY] [varchar](50) NULL,
	[Longitudes] [float] NULL,
	[Latitudes] [float] NULL,
	[Sequence] [int] NULL,
	[IsDelete] [bit] NULL,
	[CreateUserNo] [varchar](50) NULL,
	[CreateUserName] [nvarchar](50) NULL,
	[CreateTime] [datetime] NULL,
	[UpdateUserNo] [varchar](50) NULL,
	[UpdateUserName] [nvarchar](50) NULL,
	[UpdateTime] [datetime] NULL,
 CONSTRAINT [PK_GEO_BusinessDistrict] PRIMARY KEY CLUSTERED 
(
	[BusinessDistrictID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
) ON [PRIMARY]

GO

SET ANSI_PADDING OFF
GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'排列顺序' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'GEO_BusinessDistrict', @level2type=N'COLUMN',@level2name=N'Sequence'
GO

EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'业务行政区信息表' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'GEO_BusinessDistrict'
GO


-- 学校表增加字段
--学校状态 1有效,0,无效
ALTER TABLE [dbo].[EDU_School] ADD SchoolStatus  BIT NULL DEFAULT ((1))		

--学校户口限制
ALTER TABLE [dbo].[EDU_School] ADD SchoolLimit    [nvarchar](10)			

-- 房间表增加字段
--得房率
ALTER TABLE [dbo].[EST_House] ADD AreaNetRate  [decimal](18, 2) NULL  DEFAULT ((0))
--层高
ALTER TABLE [dbo].[EST_House] ADD FloorHeight [decimal](18, 2) NULL  DEFAULT ((0))
--对应楼层ID
ALTER TABLE [dbo].[EST_House] ADD FloorID  INT  NULL  DEFAULT ((0))


 [dbo].[EST_House] 新增 FloorID
 
 
 
 
 -- 楼盘表增加字段
--小区图锁定
ALTER TABLE [dbo].[EST_Estate] ADD IsEstateImgLock  BIT  NULL  DEFAULT ((0))  

-- 只租不售
ALTER TABLE [dbo].[EST_Estate] ADD IsOnlyRent  BIT NULL DEFAULT ((0))

--官网名称
ALTER TABLE [dbo].[EST_Estate] ADD EstateWebName  NVARCHAR(100) NULL 	

-- 禁止放盘
ALTER TABLE [dbo].[EST_Estate] ADD NoPublic  BIT NULL DEFAULT ((0))



-- 学校表增加字段
--招生电话
ALTER TABLE [dbo].[EDU_School] ADD EnrollmentTel   [nvarchar](20)	NULL 	

--排序分
ALTER TABLE [dbo].[EDU_School] ADD [Sequence]  INT  NULL  DEFAULT ((0))  

--推荐标签
ALTER TABLE [dbo].[EDU_School] ADD RecommendLabel    [nvarchar](100)	NULL 

--交通情况
ALTER TABLE [dbo].[EDU_School] ADD TrafficInfo    [nvarchar](500)	NULL 

--所获奖项
ALTER TABLE [dbo].[EDU_School] ADD AwardsInfo    [nvarchar](500)	NULL 

--硬件设施
ALTER TABLE [dbo].[EDU_School] ADD FacilitiesInfo    [nvarchar](500)	NULL

--校长介绍
ALTER TABLE [dbo].[EDU_School] ADD HeadMasterInfo    [nvarchar](500)	NULL 	

--师资力量
ALTER TABLE [dbo].[EDU_School] ADD TeachersInfo    [nvarchar](500)	NULL 

--特色标签
ALTER TABLE [dbo].[EDU_School] ADD FeatureLabel    [nvarchar](100) NULL 


--入学年份
ALTER TABLE [dbo].[EDU_School] ADD EnrollmentYear     [int]  NULL

--入学积分
ALTER TABLE [dbo].[EDU_School] ADD EnrollmentScore    [decimal](18, 2) NULL  DEFAULT ((0))

--楼盘 房企名称名称其他
ALTER TABLE [dbo].[EST_Estate] ADD DeveloperOther  NVARCHAR(100) NULL 

--栋座 楼盘商业类型(1:住宅,2:商业:3写字楼)
ALTER TABLE [dbo].[EST_Building] ADD EstateBusinessType [int] NOT NULL DEFAULT ((0))

--楼层 楼盘商业类型(1:住宅,2:商业:3写字楼)
ALTER TABLE [dbo].[EST_BuildingFloor] ADD EstateBusinessType [int] NOT NULL DEFAULT ((0))


-- 楼盘户型图数量
ALTER TABLE [dbo].[Est_EstateStatistics] ADD HouseTypeImgNum [int] NOT NULL DEFAULT ((0))
--大楼盘子盘数量
ALTER TABLE [dbo].[Est_EstateStatistics] ADD EstateNum [int] NOT NULL DEFAULT ((0))
--楼书数量
ALTER TABLE [dbo].[Est_EstateStatistics] ADD EstateFileNum [int] NOT NULL DEFAULT ((0))



CREATE TABLE [dbo].[EST_EstateFile](
    [EstateFileID] [bigint] IDENTITY(1,1) NOT NULL,
    [EstateID] [int] NULL,
    [FilePath] [varchar](300) NULL,
    [FileTitle] [nvarchar](50) NULL,
    [FileDesc] [nvarchar](50) NULL,
    [IsDefault] [bit] NULL,
    [Sequence] [int] NULL,
    [IsDelete] [bit] NULL,
    [CreateUserNo] [varchar](50) NULL,
    [CreateUserName] [nvarchar](50) NULL,
    [CreateTime] [datetime] NULL,
    [UpdateUserNo] [varchar](50) NULL,
    [UpdateUserName] [nvarchar](50) NULL,
    [UpdateTime] [datetime] NULL,
    CONSTRAINT [PK_EST_EstateFile] PRIMARY KEY CLUSTERED
(
[EstateFileID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
    ) ON [PRIMARY]

    GO

    SET ANSI_PADDING OFF
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'文件ID' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateFile', @level2type=N'COLUMN',@level2name=N'EstateFileID'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'楼盘ID' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateFile', @level2type=N'COLUMN',@level2name=N'EstateID'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'文件地址' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateFile', @level2type=N'COLUMN',@level2name=N'FilePath'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'文件名称' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateFile', @level2type=N'COLUMN',@level2name=N'FileTitle'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'文件描述' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateFile', @level2type=N'COLUMN',@level2name=N'FileDesc'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'是否默认' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateFile', @level2type=N'COLUMN',@level2name=N'IsDefault'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'排序' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateFile', @level2type=N'COLUMN',@level2name=N'Sequence'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'是否删除' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_EstateFile', @level2type=N'COLUMN',@level2name=N'IsDelete'
    GO


--初始化栋座房间数量

UPDATE A
SET A.[RoomNumber]=ISNULL((SELECT SUM(CASE WHEN [IsRecycleBin]=0 AND [IsDelete]=0 THEN 1 ELSE 0 END) AS Num
                           FROM [dbo].[EST_House]
    WHERE BuildingID=A.BuildingID ),0)
    FROM [dbo].[EST_Building] A



修改序列起始值
Seq_EstateImgID

EST_Estate_AdditionInfo
楼盘优势 EstateAdvantage




UPDATE H SET  H.[EstateID] =B.EstateID
    FROM [EST_House] AS H
      INNER JOIN [EST_Building] B ON H.BuildingID = B.BuildingID where H.[EstateID]<>B.EstateID


--楼盘 电梯数量
ALTER TABLE [dbo].[EST_Estate] ADD ElevatorNumber NVARCHAR(50)  NULL


--楼盘 土地用途变更int
ALTER TABLE  [dbo].[EST_Estate]  ALTER COLUMN LandUsage [int]

--字典参数新增关联uplink的id
ALTER TABLE [dbo].[ORM_EnumItemID] ADD Parameter_Id  INT  NULL  DEFAULT ((0))  


-- 创建安居客token表
CREATE TABLE [dbo].[CFG_AnjukeToken](
	[Token] [nvarchar](50) NOT NULL,
	[UpdateTime] [datetime] NULL,
) ON [PRIMARY]

GO


--修改异常
ALTER TABLE  [dbo].[LOG_ErrorLog]  ALTER COLUMN [Exception] varchar(MAX)   NULL
ALTER TABLE  LOG_InterfaceVisit  ALTER COLUMN Message varchar(MAX)   NULL
ALTER TABLE  LOG_InterfaceVisit  ALTER COLUMN MethodName varchar(100)   NULL
ALTER TABLE  LOG_InterfaceVisit  ALTER COLUMN Request  varchar(MAX)   NULL
ALTER TABLE  LOG_InterfaceVisit  ALTER COLUMN Response varchar(MAX)   NULL

--楼盘 物业类型
ALTER TABLE [dbo].[EST_Estate] ADD FloorHeightType INT NULL

--楼栋楼层 空调计费方式
ALTER TABLE [dbo].[EST_BuildingFloor] ADD AirFeeType INT NULL

--删除表约束，执行修改字段类型，表约束可能会变动，具体看执行库表信息
ALTER TABLE [dbo].[EDU_School] DROP CONSTRAINT DF__EDU_Schoo__Enrol__666B225D
ALTER TABLE [dbo].[EDU_School] ALTER COLUMN EnrollmentScore NVARCHAR(100) NULL





--栋座楼层自增长
DECLARE @TempSeqStart BIGINT
set @TempSeqStart=(SELECT MAX([FloorID]) FROM [dbo].[EST_BuildingFloor])+1
exec('CREATE SEQUENCE [dbo].[Seq_BuildingFloorID]  AS [bigint]
   START WITH ' + @TempSeqStart +
'  INCREMENT BY 1
MINVALUE 1
MAXVALUE 9223372036854775807
CACHE
;')

--取消自增长

EXEC sp_rename 'EST_BuildingFloor','EST_BuildingFloorTemp'

CREATE TABLE [dbo].[EST_BuildingFloor](
    [FloorID] bigint NOT NULL,
    [BuildingID] [bigint] NOT NULL,
    [FloorName] [nvarchar](20) NULL,
    [MappingFloorID] [bigint] NOT NULL,
    [PropertyUsage] [int] NULL,
    [RoomNoRule] [int] NULL,
    [PropertyRightYears] [int] NULL,
    [ElectricityType] [nvarchar](10) NULL,
    [WaterType] [nvarchar](10) NULL,
    [PropertyManagementFeeDesc] [nvarchar](50) NULL,
    [ElevatorNumber] [int] NULL,
    [ElevatorRoomNumber] [int] NULL,
    [FloorHight] [decimal](18, 2) NULL DEFAULT ((0)),
    [FloorArea] [decimal](18, 2) NULL DEFAULT ((0)),
    [AirConditioningOpenTime] [nvarchar](100) NULL,
    [AirFeeDesc] [nvarchar](100) NULL,
    [FloorDESC] [nvarchar](100) NULL,
    [IsOnlyRent] [bit] NULL DEFAULT ((0)),
    [NoPublic] [bit] NULL DEFAULT ((0)),
    [IsDelete] [bit] NULL DEFAULT ((0)),
    [CreateUserNo] [varchar](50) NULL,
    [CreateUserName] [nvarchar](50) NULL,
    [CreateTime] [datetime] NULL,
    [UpdateUserNo] [varchar](50) NULL,
    [UpdateUserName] [nvarchar](50) NULL,
    [UpdateTime] [datetime] NULL,
    [EstateBusinessType] [int] NOT NULL DEFAULT ((0)),
    [AirFeeType] [int] NULL,
    CONSTRAINT [PK_EST_BuildingFloor] PRIMARY KEY CLUSTERED
(
[FloorID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
    ) ON [PRIMARY]

    GO

    SET ANSI_PADDING OFF
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'栋座ID' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'BuildingID'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'楼层名称' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'FloorName'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'MappingFloorID' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'MappingFloorID'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'物业用途' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'PropertyUsage'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'房号规则' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'RoomNoRule'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'产权年限' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'PropertyRightYears'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'用电类型' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'ElectricityType'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'用水类型' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'WaterType'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'物业管理费' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'PropertyManagementFeeDesc'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'梯数' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'ElevatorNumber'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'梯户数' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'ElevatorRoomNumber'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'层高' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'FloorHight'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'楼层面积' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'FloorArea'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调开放时间' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'AirConditioningOpenTime'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'空调费' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'AirFeeDesc'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'楼层描述' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'FloorDESC'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'只租不售' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'IsOnlyRent'
    GO

    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'禁止放盘' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_BuildingFloor', @level2type=N'COLUMN',@level2name=N'NoPublic'
    GO


    insert into [dbo].[EST_BuildingFloor] ([FloorID]
    ,[BuildingID]
    ,[FloorName]
    ,[MappingFloorID]
    ,[PropertyUsage]
    ,[RoomNoRule]
    ,[PropertyRightYears]
    ,[ElectricityType]
    ,[WaterType]
    ,[PropertyManagementFeeDesc]
    ,[ElevatorNumber]
    ,[ElevatorRoomNumber]
    ,[FloorHight]
    ,[FloorArea]
    ,[AirConditioningOpenTime]
    ,[AirFeeDesc]
    ,[FloorDESC]
    ,[IsOnlyRent]
    ,[NoPublic]
    ,[IsDelete]
    ,[CreateUserNo]
    ,[CreateUserName]
    ,[CreateTime]
    ,[UpdateUserNo]
    ,[UpdateUserName]
    ,[UpdateTime]
    ,[EstateBusinessType]
    ,[AirFeeType])

select  [FloorID]
        ,[BuildingID]
        ,[FloorName]
        ,[MappingFloorID]
        ,[PropertyUsage]
        ,[RoomNoRule]
        ,[PropertyRightYears]
        ,[ElectricityType]
        ,[WaterType]
        ,[PropertyManagementFeeDesc]
        ,[ElevatorNumber]
        ,[ElevatorRoomNumber]
        ,[FloorHight]
        ,[FloorArea]
        ,[AirConditioningOpenTime]
        ,[AirFeeDesc]
        ,[FloorDESC]
        ,[IsOnlyRent]
        ,[NoPublic]
        ,[IsDelete]
        ,[CreateUserNo]
        ,[CreateUserName]
        ,[CreateTime]
        ,[UpdateUserNo]
        ,[UpdateUserName]
        ,[UpdateTime]
        ,[EstateBusinessType]
        ,[AirFeeType] from [dbo].[EST_BuildingFloorTemp]

drop table  [dbo].[EST_BuildingFloorTemp]

ALTER PROC [dbo].[SP_HDC_EDIT_EDU_BuildingFloor]
ALTER PROC [dbo].[SP_HDC_BATCHADD_BuildingFloor]

alter table [dbo].[EST_House] alter column [FloorID]  bigint   null;

ALTER TABLE [dbo].[EST_House] ADD  DEFAULT ((0)) FOR [FloorID]


--EstateBusinessType varchar(20)

alter table [dbo].[EST_Building] alter column EstateBusinessType  varchar(20)   null;
alter table [dbo].[EST_Estate] alter column EstateBusinessType  varchar(20)   null;

ALTER PROC [dbo].[SP_HDC_BATCHADD_BuildingFloor]
ALTER PROC [dbo].[SP_HDC_EDIT_EDU_BuildingFloor]
ALTER PROC [dbo].[SP_HDC_EDIT_EST_Building]
ALTER PROC [dbo].[SP_HDC_EDIT_EST_Estate]
ALTER VIEW [dbo].[V_HDC_EST_Building]
ALTER VIEW [dbo].[V_HDC_EST_Estate]


--初始化
DECLARE normal_cursor CURSOR
	FOR SELECT distinct [BuildingID] from  [dbo].[EST_Building];

declare @BuildingID BIGINT
OPEN normal_cursor;--打开游标

FETCH NEXT FROM normal_cursor INTO @BuildingID;--通过FETCH操作抓取数据存储到变量中
while @@FETCH_STATUS = 0    --返回被 FETCH语句执行的最后游标的状态--
begin
        PRINT @BuildingID --打印FETCH得到的元组
--更新EST_Building EstateBusinessType
		declare @BuildingEstateBusinessType varchar(20)
		set @BuildingEstateBusinessType=ISNULL(stuff((select distinct ','+Convert(varchar,EstateBusinessType) from [dbo].[EST_BuildingFloor]  WITH(NOLOCK)  where IsDelete=0 and BuildingID=@BuildingID and EstateBusinessType<>0
        for xml path('')),1,1,'')   ,'')

		declare @BuildingOldEstateBusinessType varchar(20)
		set @BuildingOldEstateBusinessType=ISNULL((select Convert(varchar,EstateBusinessType)  from [dbo].[EST_Building] WITH(NOLOCK) where BuildingID=@BuildingID),'')
		IF(@BuildingOldEstateBusinessType<>@BuildingEstateBusinessType)
BEGIN
UPDATE [dbo].[EST_Building] SET EstateBusinessType=@BuildingEstateBusinessType,[UpdateTime]=GETDATE() WHERE BuildingID=@BuildingID
END
		--更新[dbo].[EST_Estate] EstateBusinessType
		declare @EstateEstateBusinessType varchar(20)
		set @EstateEstateBusinessType=ISNULL(stuff((select distinct ','+Convert(varchar,eb.EstateBusinessType)
										from  [dbo].[EST_BuildingFloor] eb
											where eb.[BuildingID] in
											(
											select [BuildingID] from [dbo].[EST_Building] WITH(NOLOCK)  where [EstateID]  in
											(
											   select [EstateID] from [dbo].[EST_Building] WITH(NOLOCK) where [BuildingID]=@BuildingID
											)
											and IsDelete=0
											)
											and eb.IsDelete=0 AND eb.EstateBusinessType<>0
										   for xml path('')),1,1,'')  ,'')

		declare @EstateOldEstateBusinessType varchar(20)
		set @EstateOldEstateBusinessType=ISNULL((select top 1 Convert(varchar,EstateBusinessType) from [dbo].[EST_Estate] WITH(NOLOCK)  where [EstateID]  in
											(
											   select [EstateID] from [dbo].[EST_Building]  WITH(NOLOCK) where [BuildingID]=@BuildingID
											) ),'')
       IF(@EstateOldEstateBusinessType<>@EstateEstateBusinessType)
BEGIN
UPDATE  [dbo].[EST_Estate] SET EstateBusinessType=@EstateEstateBusinessType,[UpdateTime]=GETDATE() WHERE [EstateID]  in
    (
    select [EstateID] from [dbo].[EST_Building] WITH(NOLOCK) where [BuildingID]=@BuildingID
    )
END
fetch next from normal_cursor into @BuildingID
end
CLOSE normal_cursor;
deallocate normal_cursor;   --释放游标


UPDATE [dbo].[EST_Estate]  SET EstateBusinessType='' WHERE LEN(EstateBusinessType)<2

UPDATE [dbo].[EST_Building]  SET EstateBusinessType='' WHERE LEN(EstateBusinessType)<2



ALTER VIEW [dbo].[V_APlus_Est_Building]

ALTER VIEW [dbo].[V_Aplus_EST_Estate]


alter table [dbo].[LOG_InterfaceVisit] add  CreateUserName  varchar(20)   null;

alter table [dbo].[LOG_InterfaceVisit] add  CreateUserNo  varchar(20)   null;

--楼盘表新增房源类型字段
ALTER TABLE [dbo].[EST_Estate] ADD DistrictType INT NULL;

ALTER TABLE [dbo].[EST_HouseTypeImg] ADD Grade  int default(0) not NULL;

ALTER TABLE [dbo].[EST_HouseTypeImg] ADD    HouseTypePrimary nvarchar(30) NULL;

--是否是A+推送 是的话才会修改
ALTER TABLE [dbo].[ORM_House_HouseTypeImg] ADD IsFromAplus  bit default(0) not NULL;

create index INDEX_HouseTypePrimary on [dbo].[EST_HouseTypeImg](HouseTypePrimary);
--添加户型图多张所需ID
ALTER PROC [dbo].[SP_GetBatchID]

--板块增加地图坐标围栏
ALTER TABLE [dbo].[GEO_Gscope] ADD [MapPoints] [nvarchar](max) NULL

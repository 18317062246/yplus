10.28.21.158

sh_for_max
123456






-- 楼盘状态 1:激活,2:冻结 页面没有
ALTER TABLE [dbo].[EST_Estate] ADD EstateStatus [int] NULL
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'楼盘状态 1:激活,2:冻结 页面没有' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_Estate', @level2type=N'COLUMN',@level2name=N'EstateStatus'
    GO
-- 是否豪宅盘
ALTER TABLE [dbo].[EST_Estate] ADD IsLuxurious bit NULL DEFAULT 0
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'是否豪宅盘 1 是 0 不是' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_Estate', @level2type=N'COLUMN',@level2name=N'IsLuxurious'
    GO

-- 街道ID
ALTER TABLE [dbo].[EST_Estate] ADD StreetID int NULL
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'街道ID' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_Estate', @level2type=N'COLUMN',@level2name=N'StreetID'
    GO

-- 片区归属部门
ALTER TABLE [dbo].[GEO_BusinessZone] ADD DepartmentName [nvarchar](200) NULL
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'归属部门' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'GEO_BusinessZone', @level2type=N'COLUMN',@level2name=N'DepartmentName'
    GO
-- 片区地图围栏坐标
ALTER TABLE [dbo].[GEO_BusinessZone] ADD MapPoints [nvarchar](MAX) NULL
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'地图围栏坐标' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'GEO_BusinessZone', @level2type=N'COLUMN',@level2name=N'MapPoints'
    GO

ALTER TABLE  [dbo].[GEO_Street] ADD MapPoints [nvarchar](MAX) NULL
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'地图围栏坐标' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'GEO_Street', @level2type=N'COLUMN',@level2name=N'MapPoints'
    GO

--修改街道信息
ALTER TABLE [dbo].[GEO_Street] ALTER COLUMN  [StreetCode] [nvarchar](20)  NULL

-- 房间增加禁止开售盘
ALTER TABLE [dbo].[EST_House] ADD NoPublicSale [bit] NULL DEFAULT(0)
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'禁止开售盘' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_House', @level2type=N'COLUMN',@level2name=N'NoPublicSale'
    GO
-- 房间增加禁止开租盘盘
ALTER TABLE [dbo].[EST_House] ADD NoPublicRent [bit] NULL DEFAULT(0)
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'禁止开租盘盘' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_House', @level2type=N'COLUMN',@level2name=N'NoPublicRent'
    GO
-- 栋座增加禁止开售盘
ALTER TABLE [dbo].[EST_Building] ADD NoPublicSale [bit] NULL DEFAULT(0)
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'禁止开租盘盘' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_Building', @level2type=N'COLUMN',@level2name=N'NoPublicSale'
    GO
-- 栋座增加禁止开租盘盘
ALTER TABLE [dbo].[EST_Building] ADD NoPublicRent [bit] NULL DEFAULT(0)
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'禁止开租盘盘' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_Building', @level2type=N'COLUMN',@level2name=N'NoPublicRent'
    GO
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'楼盘类别  一手：2 二手：3' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_Estate', @level2type=N'COLUMN',@level2name=N'MarketLevel'
    GO



ALTER TABLE [dbo].[EST_HouseTypeImg]
ALTER COLUMN  [HouseTypePrimary] NVARCHAR(50);
UPDATE [dbo].[CFG_EnumItem] SET ItemName='住宅片区' WHERE ItemName='地理片区';
UPDATE [dbo].[CFG_EnumItem] SET ItemName='住宅战区' WHERE ItemName='官网行政区';

INSERT INTO [dbo].[CFG_EnumItem](EnumID,ItemName,ItemNo,Sequence,IsDelete,CreateTime)
VALUES(12,'写字楼战区',280,1,0,GETDATE());
INSERT INTO [dbo].[CFG_EnumItem](EnumID,ItemName,ItemNo,Sequence,IsDelete,CreateTime)
VALUES(12,'写字楼片区',290,1,0,GETDATE());
INSERT INTO [dbo].[CFG_EnumItem](EnumID,ItemName,ItemNo,Sequence,IsDelete,CreateTime)
VALUES(12,'工商铺战区',300,1,0,GETDATE());
INSERT INTO [dbo].[CFG_EnumItem](EnumID,ItemName,ItemNo,Sequence,IsDelete,CreateTime)
VALUES(12,'工商铺片区',310,1,0,GETDATE());

INSERT INTO [dbo].[CFG_EnumItem](EnumID,ItemName,ItemNo,Sequence,IsDelete,CreateTime)
VALUES(11,'大盘管理',60,6,0,GETDATE());


--楼盘管理
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(304,324);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(304,326);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(304,322);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(304,323);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(304,374);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(304,387);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(304,317);

--字典参数
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(305,314);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(305,312);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(305,439);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(305,440);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(305,441);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(305,442);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(305,311);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(305,313);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(305,317);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(305,318);

--楼盘框架
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(306,326);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(306,308);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(306,309);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(306,310);

--回收站
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(361,362);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(361,363);
--学校管理
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(388,322);
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(388,316);
--大盘管理
INSERT INTO [dbo].[ORM_EnumItemRelation](ItemID,RelationItemID)
VALUES(443,326);
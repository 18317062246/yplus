<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
{{if businessDistrictName!='无'&&businessDistrictName!=''&&businessDistrictName!=null}}住宅战区/住宅片区：{{= businessDistrictName}}/{{= businessZoneName}}{{/if}}<br>
{{if shopDistrictName!='无'&&shopDistrictName!=''&&shopDistrictName!=null}}商铺战区/商铺片区：{{= shopDistrictName}}/{{= shopZoneName}}<br>{{/if}}
{{if officeDistrictName!='无'&&officeDistrictName!=''&&officeDistrictName!=null}}写字楼战区/写字楼片区：{{= officeDistrictName}}/{{= officeZoneName}}{{/if}}
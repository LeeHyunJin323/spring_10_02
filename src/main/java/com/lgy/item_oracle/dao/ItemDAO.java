package com.lgy.item_oracle.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import com.lgy.item_oracle.dto.ItemDTO;

public class ItemDAO {

	DataSource dataSource;
	 public ItemDAO() {
//				dbcp 방식으로 db연결
				try {
					Context ctx = new InitialContext();
					dataSource = (DataSource) ctx.lookup("java:comp/env/jdbc/oracle");
				} catch (NamingException e) {
					e.printStackTrace();
			
		 
	}
	 }
	 
	 
//		게시판 목록 조회(type parameter: 게시글 객체)
		public ArrayList<ItemDTO> list() {
			Connection conn = null;
			PreparedStatement pstmt = null;
			ResultSet rs = null;

			String sql ="select name, price, description from item";
			//참조변수
			ArrayList<ItemDTO>dtos =new ArrayList<ItemDTO>();
			
			try {
				conn = dataSource.getConnection(); //db연결 객체 가져옴
				pstmt = conn.prepareStatement(sql);//sql구문 컴파일 실행준비
				rs = pstmt.executeQuery(); //구문 실행 메소드 저장
				//결과값이 있으면 반복
				while (rs.next()) {
					String name = rs.getString("name");
					int price = rs.getInt("price");
					String description = rs.getString("description");
		
					
					//하나의 게시글 객체
					ItemDTO dto = new ItemDTO(name,price,description);
					//게시글 을 추가(dtos:여러 게시글이 될수 있음)
					dtos.add(dto); 
				}
				
			} catch (Exception e) {
				//기본 메세지 출력
				e.printStackTrace();
			}finally {
				try {
					//위에 나온 순서 반대로 
					if (rs != null) rs.close();
					if (pstmt != null) pstmt.close();
					if (conn != null) conn.close();
				} catch (Exception e2) {
					e2.printStackTrace();
				}
			}
			
			return dtos;
		}
	 
		public void write(String name , String price ,String description) {
			Connection conn = null;
			PreparedStatement pstmt = null;
			String sql ="insert into item(name, price"
					+ ", description) values(?,?,?)";


			try {
				conn = dataSource.getConnection(); 
				pstmt = conn.prepareStatement(sql);
				pstmt.setString(1, name); 
				pstmt.setInt(2, Integer.parseInt(price)); 
				pstmt.setString(3, description); 
				pstmt.executeUpdate();
			} catch (Exception e) {
				e.printStackTrace();
			}finally {
				try {
					if (pstmt != null) pstmt.close();
					if (conn != null) conn.close();
				} catch (Exception e2) {
					e2.printStackTrace();
				}
			}
			
		}
	 
	 
}

package com.myspring.pro40.board.service;

import java.util.List;
import java.util.Map;


import com.myspring.pro40.board.vo.ArticleVO;
import com.myspring.pro40.member.vo.MemberVO;
import com.myspring.pro40.board.vo.ImageVO;

public interface BoardService {

	public Map listArticles(Map pagingMap) throws Exception;
	public int addNewArticle(Map articleMap) throws Exception;
//	public ArticleVO viewArticle(int articleNO) throws Exception;
	public Map viewArticle(int articleNO) throws Exception;
	public void modArticle(Map articleMap) throws Exception;
	public void removeArticle(int articleNO) throws Exception;
	
	public void removeModImage(ImageVO imageVO) throws Exception;
	
}

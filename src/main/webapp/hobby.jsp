<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	
	<form action="/servlet/my-hobby" method="get">
		<input name = "myHobbies" placeholder="취미를 입력해주세요.">
		<label title="축구">
			<input name = "myHobbies" type="checkbox" value="soccer">
			<span>축구</span>
		</label>
		
		<label title="야구">
			<input name = "myHobbies" type="checkbox" value="baseball">
			<span>야구</span>
		</label>
		
		<label title="농구">
			<input name = "myHobbies" type="checkbox" value="basketball">
			<span>농구</span>
		</label>
		
		<button>제출</button>
	</form>
	
</body>
</html>
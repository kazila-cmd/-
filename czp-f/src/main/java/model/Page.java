package model;

public class Page {
	private int totalRecords;
	private int rowPerPage;
	private int totalPage;
	private int currentPage;
	private int startRow;
	public Page() {
		totalRecords=0;
		rowPerPage=3;
		totalPage=1;
		currentPage=1;
		startRow=1;
	}
	public int getNextPageNo() {
		if(currentPage>=totalPage)
			return totalPage;
		return currentPage+1;
	}
	public int getPreviousPageNo() {
		if(currentPage<=1)
			return 1;
		return currentPage-1;
	}
	public boolean isFirstPage() {
		return currentPage==1;
	}
	public boolean isLastPate() {
		return currentPage==totalPage;
	}
	public int getTotalRecords() {
		return totalRecords;
	}
	public void setTotalRecords(int totalRecords) {
		this.totalRecords = totalRecords;
		totalPage = (totalRecords+rowPerPage-1)/rowPerPage;
		if(currentPage>totalPage)
			currentPage = totalPage;
		startRow = (currentPage-1)*rowPerPage+1;
	}
	public int getRowPerPage() {
		return rowPerPage;
	}
	public void setRowPerPage(int rowPerPage) {
		this.rowPerPage = rowPerPage;
	}
	public int getTotalPage() {
		return totalPage;
	}
	public void setTotalPage(int totalPage) {
		this.totalPage = totalPage;
	}
	public int getCurrentPage() {
		return currentPage;
	}
	public void setCurrentPage(int currentPage) {
		this.currentPage = currentPage;
	}
	public int getStartRow() {
		return startRow;
	}
	public void setStartRow(int startRow) {
		this.startRow = startRow;
	}
	
}
package com.pages;

public class PIMPage {
	
	private String bypim ="#pim";
	private String byaddEmp ="xpath=//*[text()='Add Employee']";
	private String byiFrame ="//iframe[@id='rightMenu']";
	private String byfirstName ="//input[@id='txtEmpFirstName']";
    private String bylastName ="//input[@id='txtEmpLastName']";
    private String bysaveButton ="//input[@id='btnEdit']";
    private String bybackBtn ="xpath=/html/body/div[5]/input";
    private String bysearchDropdwn ="//select[@id='loc_code']"; 
    private String bysearchFor ="//input[@id='loc_name']"; 
    private String bysearchBtn ="xpath=//*[@id=\"standardView\"]/div[2]/input[2]";
    private String byEmpname ="text=Rana Singh";
    private String byeditButton ="//input[@id='btnEditPers']"; 
    private String bychkSmoker ="//input[@id='chkSmokeFlag']"; 
    	private String byrdoSmoker ="//input[@id='gender1']"; 
    	private String byedsaveButton ="//input[@id='btnEditPers']"; 
    	private String byEmpnamechkbox ="//input[@value='0079']";
    			//tr[.//*[normalize-space()='%s']]//input[@type='checkbox']";
    			//"xpath=//*[@id=\"standardView\"]/table/tbody/tr[%d]/td[1]/input";
    	private String bydeleteButton ="//input[@value='Delete']";
    private String bydltmsg ="xpath=//span[text()='Successfully Deleted']";
    			
   
    	
	public String getPim(){
	return bypim;
    	}
	
	public String getaddEmp(){
		return byaddEmp;
	}
	
	public String getfirstName(){
		return byfirstName;
	} 
	
	
	public String getlastName(){
		return bylastName;
	}   
	
	
	public String getFrame(){
		return byiFrame;
	}   
	
	
	public String getsaveButton(){
		return bysaveButton;
	}  
	
	
	public String getbackBtn(){
		return bybackBtn;
	}  
	
	
	public String getsearchDropdwn(){
		return bysearchDropdwn;
	}  
	
	
	public String getsearchFor(){
		return bysearchFor;
	}  
	
	
	public String getsearchBtn(){
		return bysearchBtn;
	} 
	
	
	public String getEmpname(){
		return byEmpname;
	} 
	
	
	public String geteditButton(){
		return byeditButton;
	} 
	
	
	public String getchkSmoker(){
		return bychkSmoker;
	} 
	
	
	public String getrdoSmoker(){
		return byrdoSmoker;
	}
	
	
	public String getedsaveButton(){
		return byedsaveButton;
	}
	
	
	public String getEmpnamechkbox(){
		return byEmpnamechkbox;
	}
	
	
	public String getdeleteButton(){
		return bydeleteButton;
	}
	
	
	public String getdltmsg(){
		return bydltmsg;
	}


}

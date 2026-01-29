import java.io.*;
import java.util.*;
class TextFileAnalyzer
{
	public static void analyzeFile(Scanner sc)
	{
		System.out.println("Enter The File Name To Analyze:");
		String fileName=sc.nextLine();
		try
		{
			FileReader fr=new FileReader(fileName);
			BufferedReader br=new BufferedReader(fr);
			
			int lineCount=0;
			int wordCount=0;
			int charCount=0;
			String line;
			System.out.println("Analyzing File:"+fileName);
			while((line=br.readLine())!=null)
			{
				lineCount++;
				charCount+=line.length();
				
				String[] words=line.trim().split("\\s+");
				wordCount=wordCount+words.length;
			}
			System.out.println("***** Analysis Results *****");
			System.out.println("Lines:"+lineCount);
			System.out.println("Words:"+wordCount);
			System.out.println("Characters:"+charCount);
			
			if(lineCount>0)
			{
				double avg=(double)wordCount/lineCount;
				System.out.println("Average words per line:%.2f"+avg);
			}
		}catch(FileNotFoundException e)
		{
			System.out.println("File Not Found");
		}catch(IOException e)
		{
			System.out.println("Error in Reading The File");
		}
	}
	
	public static void searchInFile(Scanner sc)
	{
		System.out.println("Enter the File Name to Search in:");
		String fileName=sc.nextLine();
		
		System.out.println("Enter the Word to Search For:");
		String searchWord=sc.nextLine().toLowerCase();
		
		try
		{
			FileReader fr=new FileReader(fileName);
			BufferedReader br=new BufferedReader(fr);
			int lineNumber=0;
			int matchCount=0;
			String line;
			
			System.out.println("Searching For "+searchWord+" in file:"+fileName);
			
			while((line=br.readLine())!=null)
			{
				lineNumber++;
				String lowerCaseLine=line.toLowerCase();
				if(lowerCaseLine.contains(searchWord))
				{
					matchCount++;
					System.out.println("Line:"+lineNumber+":"+line);
					
					int countInLine=0;
					String[] words=lowerCaseLine.split("\\W+");
					for(String word:words)
					{
						if(word.equals(searchWord))
						{
							countInLine++;
						}
					}
					System.out.println("Found "+countInLine+" times in this line");
				}
			}
			if(matchCount>0)
			{
				System.out.println("Found "+searchWord+" in "+matchCount+" lines");
			}
			else
			{
				System.out.println("Word "+searchWord+" Not Found in the File");
			}
		}catch(FileNotFoundException e)
		{
			System.out.println("File Not Found");
		}catch(IOException e)
		{
			System.out.println("Error in Reading the File");
		}
	}
	
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("***** Text File Analyzer *****");
		boolean continueProgram=true;
		while(continueProgram)
		{
			System.out.println("What would you like to do?");
			System.out.println("1. Analyze a text file");
			System.out.println("2. Search for words in a file");
			System.out.println("3. Exit");
			System.out.println("Enter Your Choice (1-3):");
			String ch=sc.nextLine();
			switch(ch)
			{
				case "1":analyzeFile(sc);
						break;
				case "2":searchInFile(sc);
						break;
				case "3":continueProgram=false;
						break;
				default:
						System.out.println("Invalid Choice! Please Enter Valid Choice");
			}
		}
	}
}
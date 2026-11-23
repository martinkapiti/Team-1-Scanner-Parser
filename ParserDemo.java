public class ParserDemo {

	public static void main(String[] args) {

		// File to parse. The path is relative to the folder the program is run from.
		TokenStream tStream = new TokenStream("prog2.jay");

		ConcreteSyntax cSyntax = new ConcreteSyntax(tStream);
		Program p = cSyntax.program();
		System.out.println(p.display());

	}

}
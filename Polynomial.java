package edu.miracosta.cs113;

import java.util.LinkedList;

public class Polynomial 
{

    private LinkedList<Term> terms;

    //Constructors

    public Polynomial() 
    {
        terms = new LinkedList<>();
    }

    //Copy constructor (deep copy)
    public Polynomial(Polynomial other) 
    {
        terms = new LinkedList<>();
        for (int i = 0; i < other.getNumTerms(); i++) 
        {
            terms.add((Term) other.getTerm(i).clone());
        }
    }

    //Basic methods

    public int getNumTerms() 
    {
        return terms.size();
    }

    public Term getTerm(int index) 
    {
        return terms.get(index);
    }

    public void clear() 
    {
        terms.clear();
    }

    //Add term

    public void addTerm(Term newTerm) 
    {

        if (newTerm.getCoefficient() == 0)
            return;

        //If the list is empty then just add
        if (terms.isEmpty()) 
        {
            terms.add((Term)newTerm.clone());
            return;
        }

        for (int i = 0; i < terms.size(); i++) 
        {

            Term current = terms.get(i);

            //Combine the like terms
            if (current.getExponent() == newTerm.getExponent()) 
            {

                int newCoeff = current.getCoefficient() + newTerm.getCoefficient();

                if (newCoeff == 0) 
                {
                    terms.remove(i);
                } 
                else 
                {
                    current.setCoefficient(newCoeff);
                }
                return;
            }

            //Insert it in the descending exponent order
            if (newTerm.getExponent() > current.getExponent()) 
            {
                terms.add(i, (Term)newTerm.clone());
                return;
            }
        }

        //If it is not inserted yet, then add it at the end
        terms.add((Term)newTerm.clone());
    }

    //Add the polynomial

    public void add(Polynomial other) 
    {
        for (int i = 0; i < other.getNumTerms(); i++) 
        {
            this.addTerm(other.getTerm(i));
        }
    }

    //toString

    @Override
    public String toString() 
    {

        if (terms.isEmpty())
            return "0";

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < terms.size(); i++) 
        {

            Term t = terms.get(i);
            String termString = t.toString();

            if (i == 0) 
            {
                //Remove the leading and for first term
                if (termString.startsWith("+"))
                    termString = termString.substring(1);
            }

            sb.append(termString);

            if (i < terms.size() - 1)
                sb.append(" ");
        }

        return sb.toString();
    }
}

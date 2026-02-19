package edu.miracosta.cs113;

public class Term implements Comparable<Term>, Cloneable 
{

    private int coefficient;
    private int exponent;

    //Constructors

    //Default constructor
    public Term() 
    {
        this.coefficient = 1;
        this.exponent = 1;
    }

    //Full constructor
    public Term(int coefficient, int exponent) 
    {
        this.coefficient = coefficient;
        this.exponent = exponent;
    }

    //Copy constructor
    public Term(Term other) 
    {
        this.coefficient = other.coefficient;
        this.exponent = other.exponent;
    }

    //String constructor
    public Term(String term) 
    {
        if (term == null || term.length() == 0) 
        {
            throw new IllegalArgumentException("Invalid term string");
        }

        term = term.replace(" ", "");

        //Determine sign
        int sign = 1;
        if (term.charAt(0) == '+') 
        {
            term = term.substring(1);
        } 
        else if (term.charAt(0) == '-') 
        {
            sign = -1;
            term = term.substring(1);
        }

        if (!term.contains("x")) 
        {
            //Constant
            this.coefficient = sign * Integer.parseInt(term);
            this.exponent = 0;
        } 
        else 
        {
            String[] parts = term.split("x");

            //Coefficient
            if (parts.length == 0 || parts[0].equals("")) 
            {
                this.coefficient = sign * 1;
            } 
            else 
            {
                this.coefficient = sign * Integer.parseInt(parts[0]);
            }

            //Exponent
            if (term.contains("^")) 
            {
                this.exponent = Integer.parseInt(term.substring(term.indexOf("^") + 1));
            } 
            else 
            {
                this.exponent = 1;
            }
        }
    }

    //Getters & Setters

    public int getCoefficient() 
    {
        return coefficient;
    }

    public void setCoefficient(int coefficient) 
    {
        this.coefficient = coefficient;
    }

    public int getExponent() 
    {
        return exponent;
    }

    public void setExponent(int exponent) 
    {
        this.exponent = exponent;
    }

    public void setAll(int coefficient, int exponent) 
    {
        this.coefficient = coefficient;
        this.exponent = exponent;
    }

    //toString

    @Override
    public String toString() 
    {

        if (coefficient == 0) 
        {
            return "";
        }

        StringBuilder sb = new StringBuilder();

        //Sign
        if (coefficient > 0) 
        {
            sb.append("+");
        } 
        else 
        {
            sb.append("-");
        }

        int absCoeff = Math.abs(coefficient);

        if (exponent == 0) 
        {
            sb.append(absCoeff);
        }
        else 
        {
            if (absCoeff != 1) 
            {
                sb.append(absCoeff);
            }

            sb.append("x");

            if (exponent != 1) 
            {
                sb.append("^").append(exponent);
            }
        }

        return sb.toString();
    }

    //equals

    @Override
    public boolean equals(Object obj) 
    {
        if (!(obj instanceof Term)) 
        {
            return false;
        }

        Term other = (Term) obj;
        return this.coefficient == other.coefficient &&
               this.exponent == other.exponent;
    }

    //clone

    @Override
    public Object clone() {
        return new Term(this);
    }

    //compareTo

    @Override
    public int compareTo(Term other) 
    {
        return Integer.compare(this.exponent, other.exponent);
    }
}
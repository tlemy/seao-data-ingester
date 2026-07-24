package ca.octom8.data_ingester.Filter;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilterTest
{
    @Test
    void isYearly_returnsTrueForYearlyPrefix()
    {
        assertTrue(Filter.isYearly("Année 2024 - rapport"));
    }

    @Test
    void isYearly_returnsFalseForNonYearlyPrefix()
    {
        assertFalse(Filter.isYearly("mensuel 2024-01"));
    }

    @Test
    void isMonthly_returnsTrueForMonthlyPrefix()
    {
        assertTrue(Filter.isMonthly("mensuel janvier"));
    }

    @Test
    void isMonthly_returnsFalseForNonMonthlyPrefix()
    {
        assertFalse(Filter.isMonthly("Année 2024"));
    }

    @Test
    void isWeekly_returnsTrueForWeeklyPrefix()
    {
        assertTrue(Filter.isWeekly("hebdo semaine 01"));
    }

    @Test
    void isWeekly_returnsFalseForNonWeeklyPrefix()
    {
        assertFalse(Filter.isWeekly("mensuel fevrier"));
    }
}

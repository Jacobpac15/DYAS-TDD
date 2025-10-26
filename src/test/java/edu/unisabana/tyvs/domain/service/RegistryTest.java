package edu.unisabana.tyvs.domain.service;

import edu.unisabana.tyvs.domain.model.*;
import org.junit.Assert;
import org.junit.Test;

public class RegistryTest {

    @Test
    public void shouldRegisterValidPerson() {
        // Given a person who is alive, 30 years old, with a unique ID
        Registry registry = new Registry();
        Person person = new Person("Ana", 1, 30, Gender.FEMALE, true);

        // When I try to register them
        RegisterResult result = registry.registerVoter(person);

        // Then the result should be VALID
        Assert.assertEquals(RegisterResult.VALID, result);
    }

    @Test
    public void shouldReturnInvalidWhenPersonIsNull() {
        // Given a null person
        Registry registry = new Registry();
        Person person = null;

        // When I try to register them
        RegisterResult result = registry.registerVoter(person);

        // Then the result should be INVALID
        Assert.assertEquals(RegisterResult.INVALID, result);
    }

    @Test
    public void shouldRejectWhenIdIsZeroOrNegative() {
        // Given a person with ID = 0 or negative, age 25, and alive
        Registry registry = new Registry();
        Person personZeroId = new Person("Bob", 0, 25, Gender.MALE, true);
        Person personNegativeId = new Person("Bob", -5, 25, Gender.MALE, true);

        // When I try to register them
        RegisterResult resultZero = registry.registerVoter(personZeroId);
        RegisterResult resultNegative = registry.registerVoter(personNegativeId);

        // Then the result should be INVALID for both
        Assert.assertEquals(RegisterResult.INVALID, resultZero);
        Assert.assertEquals(RegisterResult.INVALID, resultNegative);
    }

    @Test
    public void shouldRejectDeadPerson() {
        // Given a person who is not alive
        Registry registry = new Registry();
        Person dead = new Person("Carlos", 2, 40, Gender.MALE, false);

        // When I try to register them
        RegisterResult result = registry.registerVoter(dead);

        // Then the result should be DEAD
        Assert.assertEquals(RegisterResult.DEAD, result);
    }

    @Test
    public void shouldRejectUnderageAt17() {
        // Given a person who is 17 years old, alive, and has a valid ID
        Registry registry = new Registry();
        Person underage = new Person("Diana", 3, 17, Gender.FEMALE, true);

        // When I try to register them
        RegisterResult result = registry.registerVoter(underage);

        // Then the result should be UNDERAGE
        Assert.assertEquals(RegisterResult.UNDERAGE, result);
    }

    @Test
    public void shouldAcceptAdultAt18() {
        // Given a person who is 18 years old, alive, and has a valid ID
        Registry registry = new Registry();
        Person adult = new Person("Eve", 4, 18, Gender.FEMALE, true);

        // When I try to register them
        RegisterResult result = registry.registerVoter(adult);

        // Then the result should be VALID
        Assert.assertEquals(RegisterResult.VALID, result);
    }

    @Test
    public void shouldAcceptMaxAge120() {
        // Given a person who is 120 years old, alive, and has a valid ID
        Registry registry = new Registry();
        Person elderly = new Person("Frank", 5, 120, Gender.MALE, true);

        // When I try to register them
        RegisterResult result = registry.registerVoter(elderly);

        // Then the result should be VALID
        Assert.assertEquals(RegisterResult.VALID, result);
    }

    @Test
    public void shouldRejectInvalidAgeOver120() {
        // Given a person who is 121 years old, alive, and has a valid ID
        Registry registry = new Registry();
        Person tooOld = new Person("Grace", 6, 121, Gender.FEMALE, true);

        // When I try to register them
        RegisterResult result = registry.registerVoter(tooOld);

        // Then the result should be INVALID_AGE
        Assert.assertEquals(RegisterResult.INVALID_AGE, result);
    }

    @Test
    public void shouldRejectInvalidAgeNegative() {
        // Given a person with age -1, alive, and a valid ID
        Registry registry = new Registry();
        Person invalidAge = new Person("Henry", 7, -1, Gender.MALE, true);

        // When I try to register them
        RegisterResult result = registry.registerVoter(invalidAge);

        // Then the result should be INVALID_AGE
        Assert.assertEquals(RegisterResult.INVALID_AGE, result);
    }

    @Test
    public void shouldRejectDuplicatedId() {
        // Given a person with a valid ID and another with the same ID
        Registry registry = new Registry();
        Person first = new Person("Ivy", 8, 25, Gender.FEMALE, true);
        Person duplicate = new Person("Jack", 8, 30, Gender.MALE, true);

        // When I register the first person and then the duplicate
        registry.registerVoter(first);
        RegisterResult result = registry.registerVoter(duplicate);

        // Then the result for the duplicate should be DUPLICATED
        Assert.assertEquals(RegisterResult.DUPLICATED, result);
    }
}
package com.example.zadaniekalkulatorbinarnymobilna_08_12;


import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withClassName;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withParent;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.anything;
import static org.hamcrest.Matchers.is;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

import androidx.test.espresso.DataInteraction;
import androidx.test.espresso.ViewInteraction;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.TypeSafeMatcher;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@LargeTest
@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Rule
    public ActivityScenarioRule<MainActivity> mActivityScenarioRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void mainActivityTest() {
        ViewInteraction appCompatSpinner = onView(
                allOf(withId(R.id.spinner),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        1),
                                1),
                        isDisplayed()));
        appCompatSpinner.perform(click());

        ViewInteraction appCompatSpinner2 = onView(
                allOf(withId(R.id.spinner2),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        1),
                                3),
                        isDisplayed()));
        appCompatSpinner2.perform(click());

        DataInteraction materialTextView = onData(anything())
                .inAdapterView(childAtPosition(
                        withClassName(is("android.widget.PopupWindow$PopupBackgroundView")),
                        0))
                .atPosition(6);
        materialTextView.perform(click());

        ViewInteraction materialButton = onView(
                allOf(withId(R.id.button2), withText("0"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                0),
                        isDisplayed()));
        materialButton.perform(click());

        ViewInteraction materialButton2 = onView(
                allOf(withId(R.id.button2), withText("0"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                0),
                        isDisplayed()));
        materialButton2.perform(click());

        ViewInteraction materialButton3 = onView(
                allOf(withId(R.id.button3), withText("1"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                1),
                        isDisplayed()));
        materialButton3.perform(click());

        ViewInteraction materialButton4 = onView(
                allOf(withId(R.id.button3), withText("1"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                1),
                        isDisplayed()));
        materialButton4.perform(click());

        ViewInteraction materialButton5 = onView(
                allOf(withId(R.id.button3), withText("1"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                1),
                        isDisplayed()));
        materialButton5.perform(click());

        ViewInteraction materialButton6 = onView(
                allOf(withId(R.id.button3), withText("1"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                1),
                        isDisplayed()));
        materialButton6.perform(click());

        ViewInteraction materialButton7 = onView(
                allOf(withId(R.id.button3), withText("1"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                1),
                        isDisplayed()));
        materialButton7.perform(click());

        ViewInteraction materialButton8 = onView(
                allOf(withId(R.id.button3), withText("1"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                1),
                        isDisplayed()));
        materialButton8.perform(click());

        ViewInteraction materialButton9 = onView(
                allOf(withId(R.id.button3), withText("1"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                1),
                        isDisplayed()));
        materialButton9.perform(click());

        ViewInteraction materialButton10 = onView(
                allOf(withId(R.id.button3), withText("1"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                1),
                        isDisplayed()));
        materialButton10.perform(click());

        ViewInteraction materialButton11 = onView(
                allOf(withId(R.id.button3), withText("1"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                1),
                        isDisplayed()));
        materialButton11.perform(click());

        ViewInteraction materialButton12 = onView(
                allOf(withId(R.id.button3), withText("1"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                1),
                        isDisplayed()));
        materialButton12.perform(click());

        ViewInteraction materialButton13 = onView(
                allOf(withId(R.id.button3), withText("1"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                1),
                        isDisplayed()));
        materialButton13.perform(click());

        ViewInteraction materialButton14 = onView(
                allOf(withId(R.id.button3), withText("1"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                1),
                        isDisplayed()));
        materialButton14.perform(click());

        ViewInteraction materialButton15 = onView(
                allOf(withId(R.id.button2), withText("0"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                0),
                        isDisplayed()));
        materialButton15.perform(click());

        ViewInteraction appCompatSpinner3 = onView(
                allOf(withId(R.id.spinner),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        1),
                                1),
                        isDisplayed()));
        appCompatSpinner3.perform(click());

        DataInteraction materialTextView2 = onData(anything())
                .inAdapterView(childAtPosition(
                        withClassName(is("android.widget.PopupWindow$PopupBackgroundView")),
                        0))
                .atPosition(14);
        materialTextView2.perform(click());

        ViewInteraction materialButton16 = onView(
                allOf(withId(R.id.button8), withText("6"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                6),
                        isDisplayed()));
        materialButton16.perform(click());

        ViewInteraction materialButton17 = onView(
                allOf(withId(R.id.button7), withText("5"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                5),
                        isDisplayed()));
        materialButton17.perform(click());

        ViewInteraction materialButton18 = onView(
                allOf(withId(R.id.button12), withText("A"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                10),
                        isDisplayed()));
        materialButton18.perform(click());

        ViewInteraction materialButton19 = onView(
                allOf(withId(R.id.button16), withText("E"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                14),
                        isDisplayed()));
        materialButton19.perform(click());

        ViewInteraction materialButton20 = onView(
                allOf(withId(R.id.button16), withText("E"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                14),
                        isDisplayed()));
        materialButton20.perform(click());

        ViewInteraction materialButton21 = onView(
                allOf(withId(R.id.button17), withText("F"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                15),
                        isDisplayed()));
        materialButton21.perform(click());

        ViewInteraction materialButton22 = onView(
                allOf(withId(R.id.button16), withText("E"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                14),
                        isDisplayed()));
        materialButton22.perform(click());

        ViewInteraction materialButton23 = onView(
                allOf(withId(R.id.button12), withText("A"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                10),
                        isDisplayed()));
        materialButton23.perform(click());

        ViewInteraction materialButton24 = onView(
                allOf(withId(R.id.button11), withText("9"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                9),
                        isDisplayed()));
        materialButton24.perform(click());

        ViewInteraction materialButton25 = onView(
                allOf(withId(R.id.button15), withText("D"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                13),
                        isDisplayed()));
        materialButton25.perform(click());

        ViewInteraction materialButton26 = onView(
                allOf(withId(R.id.button14), withText("C"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                12),
                        isDisplayed()));
        materialButton26.perform(click());

        ViewInteraction materialButton27 = onView(
                allOf(withId(R.id.button10), withText("8"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                8),
                        isDisplayed()));
        materialButton27.perform(click());

        ViewInteraction materialButton28 = onView(
                allOf(withId(R.id.button7), withText("5"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                5),
                        isDisplayed()));
        materialButton28.perform(click());

        ViewInteraction materialButton29 = onView(
                allOf(withId(R.id.button5), withText("3"),
                        childAtPosition(
                                childAtPosition(
                                        withId(R.id.main),
                                        2),
                                3),
                        isDisplayed()));
        materialButton29.perform(click());

        ViewInteraction materialButton30 = onView(
                allOf(withId(R.id.button18), withText("Przelicz"),
                        childAtPosition(
                                allOf(withId(R.id.main),
                                        childAtPosition(
                                                withId(android.R.id.content),
                                                0)),
                                3),
                        isDisplayed()));
        materialButton30.perform(click());

        ViewInteraction materialButton31 = onView(
                allOf(withId(R.id.button18), withText("Przelicz"),
                        childAtPosition(
                                allOf(withId(R.id.main),
                                        childAtPosition(
                                                withId(android.R.id.content),
                                                0)),
                                3),
                        isDisplayed()));
        materialButton31.perform(click());

        ViewInteraction materialButton32 = onView(
                allOf(withId(R.id.button18), withText("Przelicz"),
                        childAtPosition(
                                allOf(withId(R.id.main),
                                        childAtPosition(
                                                withId(android.R.id.content),
                                                0)),
                                3),
                        isDisplayed()));
        materialButton32.perform(click());

        ViewInteraction button = onView(
                allOf(withId(R.id.button17), withText("F"),
                        withParent(withParent(withId(R.id.main))),
                        isDisplayed()));
        button.check(matches(isDisplayed()));
    }

    private static Matcher<View> childAtPosition(
            final Matcher<View> parentMatcher, final int position) {

        return new TypeSafeMatcher<View>() {
            @Override
            public void describeTo(Description description) {
                description.appendText("Child at position " + position + " in parent ");
                parentMatcher.describeTo(description);
            }

            @Override
            public boolean matchesSafely(View view) {
                ViewParent parent = view.getParent();
                return parent instanceof ViewGroup && parentMatcher.matches(parent)
                        && view.equals(((ViewGroup) parent).getChildAt(position));
            }
        };
    }
}

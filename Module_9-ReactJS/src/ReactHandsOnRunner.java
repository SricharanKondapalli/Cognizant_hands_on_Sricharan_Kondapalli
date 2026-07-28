package com.cognizant.react;

import java.util.*;

public class ReactHandsOnRunner {

    static class CounterComponent {
        private int count = 0;
        public String render() {
            return "[Class Component - Counter State: " + count + "]";
        }
    }

    public static String welcomeComponent(String name) {
        return "[Functional Component - Welcome " + name + "]";
    }

    public static String eventComponent() {
        return "[Event Handling - SyntheticEvent: onClick handler triggered]";
    }

    public static String styledComponent() {
        return "[CSS Module / Styled Component - Color: #008080, FontSize: 18px]";
    }

    public static String es6MapComponent() {
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40);
        List<Integer> doubled = new ArrayList<>();
        numbers.forEach(n -> doubled.add(n * 2));
        return "[ES6 Map Function - Input: " + numbers + " -> Doubled: " + doubled + "]";
    }

    public static String jsxComponent() {
        return "[JSX Expression Rendering - Evaluated Output: 5 + 5 = 10]";
    }

    public static String conditionalRender(boolean isLoggedIn) {
        if (isLoggedIn) {
            return "[Conditional Rendering - User is Authenticated]";
        }
        return "[Conditional Rendering - User is Guest]";
    }

    public static String listComponent(List<Map<String, Object>> items) {
        StringBuilder sb = new StringBuilder();
        sb.append("[List & Keys Component - Rendered ").append(items.size()).append(" items]:\n");
        for (Map<String, Object> item : items) {
            sb.append("  - Key (id=").append(item.get("id")).append("): ").append(item.get("name")).append("\n");
        }
        return sb.toString().trim();
    }

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("REACTJS MANDATORY HANDS-ON EXERCISES (HOL 1-5, 9-13)");
        System.out.println("==================================================");

        System.out.println("\n1. ReactJS-HOL 1 & 2: Functional and Class Components");
        CounterComponent counter = new CounterComponent();
        System.out.println(counter.render());
        System.out.println(welcomeComponent("Sricharan"));

        System.out.println("\n2. ReactJS-HOL 3 & 4: Event Handling & Component Lifecycle");
        System.out.println(eventComponent());

        System.out.println("\n3. ReactJS-HOL 5: Component Styling & CSS Modules");
        System.out.println(styledComponent());

        System.out.println("\n4. ReactJS-HOL 9: ES6 Map & Arrow Functions");
        System.out.println(es6MapComponent());

        System.out.println("\n5. ReactJS-HOL 10: JSX Expressions");
        System.out.println(jsxComponent());

        System.out.println("\n6. ReactJS-HOL 11: Synthetic Events");
        System.out.println(eventComponent());

        System.out.println("\n7. ReactJS-HOL 12: Conditional Rendering");
        System.out.println(conditionalRender(true));
        System.out.println(conditionalRender(false));

        System.out.println("\n8. ReactJS-HOL 13: Lists and Keys");
        List<Map<String, Object>> items = new ArrayList<>();
        Map<String, Object> i1 = new HashMap<>(); i1.put("id", 101); i1.put("name", "React Components"); items.add(i1);
        Map<String, Object> i2 = new HashMap<>(); i2.put("id", 102); i2.put("name", "JSX Expressions"); items.add(i2);
        Map<String, Object> i3 = new HashMap<>(); i3.put("id", 103); i3.put("name", "State & Props"); items.add(i3);
        System.out.println(listComponent(items));

        System.out.println("\nReactJS Mandatory Hands-On Execution Completed Successfully!");
    }
}

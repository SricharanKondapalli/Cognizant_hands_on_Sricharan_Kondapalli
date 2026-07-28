const {
    CounterComponent,
    WelcomeComponent,
    EventComponent,
    ConditionalRenderComponent,
    ListComponent,
    StyledComponent,
    ES6MapComponent,
    JSXComponent
} = require('./src/Components');

console.log("==================================================");
console.log("REACTJS MANDATORY HANDS-ON EXERCISES (HOL 1-5, 9-13)");
console.log("==================================================");

console.log("\n1. ReactJS-HOL 1 & 2: Functional and Class Components");
const counter = new CounterComponent({});
console.log(counter.render());
console.log(WelcomeComponent({ name: "Sricharan" }));

console.log("\n2. ReactJS-HOL 3 & 4: Event Handling & Component Lifecycle");
console.log(EventComponent());

console.log("\n3. ReactJS-HOL 5: Component Styling & CSS Modules");
console.log(StyledComponent());

console.log("\n4. ReactJS-HOL 9: ES6 Map & Arrow Functions");
console.log(ES6MapComponent());

console.log("\n5. ReactJS-HOL 10: JSX Expressions");
console.log(JSXComponent());

console.log("\n6. ReactJS-HOL 11: Synthetic Events");
console.log(EventComponent());

console.log("\n7. ReactJS-HOL 12: Conditional Rendering");
console.log(ConditionalRenderComponent({ isLoggedIn: true }));
console.log(ConditionalRenderComponent({ isLoggedIn: false }));

console.log("\n8. ReactJS-HOL 13: Lists and Keys");
const sampleList = [
    { id: 101, name: "React Basics" },
    { id: 102, name: "JSX Rendering" },
    { id: 103, name: "State & Hooks" }
];
console.log(ListComponent({ items: sampleList }));

console.log("\nReactJS Mandatory Hands-On Execution Completed Successfully!");

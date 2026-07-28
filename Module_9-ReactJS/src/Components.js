const React = {
    createElement(type, props, ...children) {
        return { type, props: { ...props, children } };
    }
};

class CounterComponent {
    constructor(props) {
        this.props = props;
        this.state = { count: 0 };
    }
    render() {
        return `[Class Component - Counter: ${this.state.count}]`;
    }
}

function WelcomeComponent(props) {
    return `[Functional Component - Welcome ${props.name}]`;
}

function EventComponent() {
    const handleClick = () => "Button Clicked Successfully!";
    return `[Event Handling - ${handleClick()}]`;
}

function ConditionalRenderComponent(props) {
    if (props.isLoggedIn) {
        return "[Conditional Rendering - User is Logged In]";
    }
    return "[Conditional Rendering - User is Guest]";
}

function ListComponent(props) {
    const items = props.items.map(item => `Item ID: ${item.id}, Name: ${item.name}`);
    return `[List & Keys Component - Rendered ${items.length} items:\n  ${items.join('\n  ')}]`;
}

function StyledComponent() {
    const style = { color: 'teal', fontSize: '18px' };
    return `[CSS Module / Styled Component - Color: ${style.color}, Font: ${style.fontSize}]`;
}

function ES6MapComponent() {
    const numbers = [10, 20, 30, 40];
    const doubled = numbers.map(n => n * 2);
    return `[ES6 Map Function - Input: ${numbers.join(', ')} -> Doubled: ${doubled.join(', ')}]`;
}

function JSXComponent() {
    return "[JSX Expressions - Dynamic Value: 5 + 5 = 10]";
}

module.exports = {
    CounterComponent,
    WelcomeComponent,
    EventComponent,
    ConditionalRenderComponent,
    ListComponent,
    StyledComponent,
    ES6MapComponent,
    JSXComponent
};

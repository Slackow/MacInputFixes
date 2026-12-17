#import <AppKit/AppKit.h>
#import <Carbon/Carbon.h>
#import <objc/runtime.h>

static BOOL (*previous)(NSView *, SEL, NSEvent *);

static BOOL performKeyEquivalent(NSView *view, SEL selector, NSEvent *event) {
    // Patched GLFW versions already handle some shortcuts.
    if (previous(view, selector, event)) return YES;
    if (event.type != NSEventTypeKeyDown || event.window != view.window ||
        view.window.firstResponder != view) return NO;

    NSEventModifierFlags mods = event.modifierFlags &
        (NSEventModifierFlagControl | NSEventModifierFlagShift |
         NSEventModifierFlagCommand | NSEventModifierFlagOption);
    BOOL control = (mods & ~NSEventModifierFlagShift) == NSEventModifierFlagControl;
    BOOL command = mods == NSEventModifierFlagCommand;
    if ((control && (event.keyCode == kVK_Tab || event.keyCode == kVK_Escape)) ||
        (command && event.keyCode == kVK_Escape)) {
        [view keyDown:event];
        return YES;
    }
    return NO;
}

__attribute__((constructor))
static void install(void) {
    Class view = NSClassFromString(@"GLFWContentView");
    if (!view) return;

    SEL selector = @selector(performKeyEquivalent:);
    Method method = class_getInstanceMethod(view, selector);
    previous = (void *)method_getImplementation(method);
    class_replaceMethod(view, selector, (IMP)performKeyEquivalent, method_getTypeEncoding(method));
}

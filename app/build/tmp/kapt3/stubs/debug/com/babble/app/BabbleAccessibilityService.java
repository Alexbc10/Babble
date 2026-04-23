package com.babble.app;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\tH\u0002J \u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007H\u0002J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u000fH\u0016J\b\u0010\u0014\u001a\u00020\u000fH\u0014J\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00170\u0016J\u0006\u0010\u0018\u001a\u00020\u0019\u00a8\u0006\u001b"}, d2 = {"Lcom/babble/app/BabbleAccessibilityService;", "Landroid/accessibilityservice/AccessibilityService;", "()V", "categorizeEquipment", "", "text", "collectAllText", "", "node", "Landroid/view/accessibility/AccessibilityNodeInfo;", "extractJobNumber", "root", "findTextNearLabel", "labels", "onAccessibilityEvent", "", "event", "Landroid/view/accessibility/AccessibilityEvent;", "onDestroy", "onInterrupt", "onServiceConnected", "scrapeEquipment", "", "", "scrapeJobData", "Lcom/babble/app/JobData;", "Companion", "app_debug"})
public final class BabbleAccessibilityService extends android.accessibilityservice.AccessibilityService {
    @org.jetbrains.annotations.Nullable()
    private static com.babble.app.BabbleAccessibilityService instance;
    @org.jetbrains.annotations.NotNull()
    public static final com.babble.app.BabbleAccessibilityService.Companion Companion = null;
    
    public BabbleAccessibilityService() {
        super();
    }
    
    @java.lang.Override()
    protected void onServiceConnected() {
    }
    
    @java.lang.Override()
    public void onAccessibilityEvent(@org.jetbrains.annotations.Nullable()
    android.view.accessibility.AccessibilityEvent event) {
    }
    
    @java.lang.Override()
    public void onInterrupt() {
    }
    
    @java.lang.Override()
    public void onDestroy() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.babble.app.JobData scrapeJobData() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.Map<java.lang.String, java.util.List<java.lang.String>> scrapeEquipment() {
        return null;
    }
    
    private final java.lang.String findTextNearLabel(android.view.accessibility.AccessibilityNodeInfo root, java.util.List<java.lang.String> labels) {
        return null;
    }
    
    private final java.lang.String extractJobNumber(android.view.accessibility.AccessibilityNodeInfo root) {
        return null;
    }
    
    private final java.util.List<java.lang.String> collectAllText(android.view.accessibility.AccessibilityNodeInfo node) {
        return null;
    }
    
    private final java.lang.String categorizeEquipment(java.lang.String text) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2 = {"Lcom/babble/app/BabbleAccessibilityService$Companion;", "", "()V", "instance", "Lcom/babble/app/BabbleAccessibilityService;", "getInstance", "()Lcom/babble/app/BabbleAccessibilityService;", "setInstance", "(Lcom/babble/app/BabbleAccessibilityService;)V", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.Nullable()
        public final com.babble.app.BabbleAccessibilityService getInstance() {
            return null;
        }
        
        public final void setInstance(@org.jetbrains.annotations.Nullable()
        com.babble.app.BabbleAccessibilityService p0) {
        }
    }
}
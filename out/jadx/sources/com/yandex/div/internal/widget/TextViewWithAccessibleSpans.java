package com.yandex.div.internal.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.internal.spannable.BitmapImageSpan;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001:\u0001;B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0011\u0010\fJ#\u0010\u0016\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010$\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00062\b\u0010#\u001a\u0004\u0018\u00010\"H\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020&H\u0014¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\r0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\r0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u0018\u00106\u001a\u000603R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109¨\u0006<"}, m150671d2 = {"Lcom/yandex/div/internal/widget/TextViewWithAccessibleSpans;", "Lcom/yandex/div/internal/widget/EllipsizedTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "N", "()V", "Lcom/yandex/div/internal/spannable/BitmapImageSpan;", TtmlNode.TAG_SPAN, "L", "(Lcom/yandex/div/internal/spannable/BitmapImageSpan;)V", "M", "", "text", "Landroid/widget/TextView$BufferType;", "type", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "contentDescription", "setContentDescription", "(Ljava/lang/CharSequence;)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "gainFocus", "direction", "Landroid/graphics/Rect;", "previouslyFocusedRect", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "dispatchHoverEvent", "(Landroid/view/MotionEvent;)Z", "Landroid/view/KeyEvent;", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "", "x", "Ljava/util/List;", "accessibleImageSpans", "y", "imageSpans", "Lcom/yandex/div/internal/widget/TextViewWithAccessibleSpans$SpanHelper;", "z", "Lcom/yandex/div/internal/widget/TextViewWithAccessibleSpans$SpanHelper;", "spanHelper", "", "A", "Ljava/lang/String;", "_contentDescription", "SpanHelper", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class TextViewWithAccessibleSpans extends EllipsizedTextView {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private String _contentDescription;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final List accessibleImageSpans;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final List imageSpans;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final SpanHelper spanHelper;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/yandex/div/internal/widget/TextViewWithAccessibleSpans$SpanHelper;", "Landroidx/customview/widget/ExploreByTouchHelper;", "<init>", "(Lcom/yandex/div/internal/widget/TextViewWithAccessibleSpans;)V", "", "id", "Lcom/yandex/div/internal/spannable/BitmapImageSpan;", "Z", "(I)Lcom/yandex/div/internal/spannable/BitmapImageSpan;", "", "x", "y", "B", "(FF)I", "", "virtualViewIds", "", "C", "(Ljava/util/List;)V", "virtualViewId", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "node", "Q", "(ILandroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V", "action", "Landroid/os/Bundle;", "arguments", "", "M", "(IILandroid/os/Bundle;)Z", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @SourceDebugExtension
    private final class SpanHelper extends ExploreByTouchHelper {
        public SpanHelper() {
            super(TextViewWithAccessibleSpans.this);
        }

        /* JADX INFO: renamed from: Z */
        private final BitmapImageSpan m123770Z(int id) {
            if (id != -1 && TextViewWithAccessibleSpans.this.accessibleImageSpans.size() != 0 && id < TextViewWithAccessibleSpans.this.accessibleImageSpans.size() && id >= 0) {
                return (BitmapImageSpan) TextViewWithAccessibleSpans.this.accessibleImageSpans.get(id);
            }
            return null;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: B */
        protected int mo28849B(float x2, float y2) {
            int i3 = 0;
            for (Object obj : TextViewWithAccessibleSpans.this.accessibleImageSpans) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                BitmapImageSpan bitmapImageSpan = (BitmapImageSpan) obj;
                if (bitmapImageSpan.getDrawnTop() <= y2 && bitmapImageSpan.getDrawnBottom() >= y2 && bitmapImageSpan.getDrawnLeft() <= x2 && bitmapImageSpan.getDrawnRight() >= x2) {
                    return i3;
                }
                i3 = i4;
            }
            return -1;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: C */
        protected void mo28850C(List virtualViewIds) {
            Intrinsics.m151744j(virtualViewIds, "virtualViewIds");
            int i3 = 0;
            for (Object obj : TextViewWithAccessibleSpans.this.accessibleImageSpans) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                virtualViewIds.add(Integer.valueOf(i3));
                i3 = i4;
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: M */
        protected boolean mo28856M(int virtualViewId, int action, Bundle arguments) {
            BitmapImageSpan.OnAccessibilityClickAction onClickAccessibilityAction;
            BitmapImageSpan bitmapImageSpanM123770Z = m123770Z(virtualViewId);
            if (bitmapImageSpanM123770Z == null || (onClickAccessibilityAction = bitmapImageSpanM123770Z.getOnClickAccessibilityAction()) == null || action != 16) {
                return false;
            }
            onClickAccessibilityAction.mo122100a();
            return true;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        /* JADX INFO: renamed from: Q */
        protected void mo28860Q(int virtualViewId, AccessibilityNodeInfoCompat node) {
            Intrinsics.m151744j(node, "node");
            BitmapImageSpan bitmapImageSpanM123770Z = m123770Z(virtualViewId);
            if (bitmapImageSpanM123770Z == null) {
                return;
            }
            node.m28383p0(bitmapImageSpanM123770Z.getAccessibilityType());
            node.m28323J0(TextViewWithAccessibleSpans.this.getContext().getPackageName());
            TextViewWithAccessibleSpans textViewWithAccessibleSpans = TextViewWithAccessibleSpans.this;
            Rect rect = new Rect(((int) bitmapImageSpanM123770Z.getDrawnLeft()) + textViewWithAccessibleSpans.getPaddingTop(), (int) bitmapImageSpanM123770Z.getDrawnTop(), ((int) bitmapImageSpanM123770Z.getDrawnRight()) + textViewWithAccessibleSpans.getPaddingLeft(), (int) bitmapImageSpanM123770Z.getDrawnBottom());
            node.m28390t0(bitmapImageSpanM123770Z.getAccessibilityDescription());
            if (bitmapImageSpanM123770Z.getOnClickAccessibilityAction() == null) {
                node.m28385q0(false);
            } else {
                node.m28385q0(true);
                node.m28356a(16);
            }
            node.m28374k0(rect);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextViewWithAccessibleSpans(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.accessibleImageSpans = new ArrayList();
        this.imageSpans = new ArrayList();
        SpanHelper spanHelper = new SpanHelper();
        this.spanHelper = spanHelper;
        ViewCompat.m27958w0(this, spanHelper);
        setAccessibilityLiveRegion(1);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a3  */
    /* JADX INFO: renamed from: N */
    private final void m123767N() {
        String string = this._contentDescription;
        if (string == null) {
            List list = this.imageSpans;
            if (list == null || list.size() == 0 || getText().length() == 0) {
                string = null;
            } else {
                CharSequence text = getText();
                SpannableString spannableString = text instanceof SpannableString ? (SpannableString) text : null;
                if (spannableString != null) {
                    List list2 = this.imageSpans;
                    ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list2, 10));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(spannableString.getSpanStart((BitmapImageSpan) it.next())));
                    }
                    List listD1 = CollectionsKt.m151116d1(arrayList, new Comparator() { // from class: com.yandex.div.internal.widget.TextViewWithAccessibleSpans$evaluateAndSetContentDescription$lambda$3$$inlined$sortedByDescending$1
                        @Override // java.util.Comparator
                        public final int compare(Object obj, Object obj2) {
                            return ComparisonsKt.m151394d(Integer.valueOf(((Number) obj2).intValue()), Integer.valueOf(((Number) obj).intValue()));
                        }
                    });
                    StringBuilder sb = new StringBuilder();
                    Iterator it2 = listD1.iterator();
                    int i3 = 0;
                    while (it2.hasNext()) {
                        int iIntValue = ((Number) it2.next()).intValue();
                        sb.append(getText().subSequence(i3, iIntValue));
                        i3 = iIntValue + 1;
                    }
                    sb.append(getText().subSequence(i3, getText().length()));
                    string = sb.toString();
                    if (string == null) {
                        string = getText().toString();
                    }
                } else {
                    string = getText().toString();
                }
            }
        }
        super.setContentDescription(string);
    }

    /* JADX INFO: renamed from: L */
    public final void m123768L(BitmapImageSpan span) {
        Intrinsics.m151744j(span, "span");
        this.imageSpans.add(span);
        if (span.getAccessibilityDescription() != null || span.getOnClickAccessibilityAction() != null) {
            this.accessibleImageSpans.add(span);
        }
        this.spanHelper.m28852F(this.accessibleImageSpans.size() - 1);
    }

    /* JADX INFO: renamed from: M */
    public final void m123769M() {
        this.accessibleImageSpans.clear();
        this.imageSpans.clear();
        this.spanHelper.m28851E();
        m123767N();
    }

    @Override // android.view.View
    protected boolean dispatchHoverEvent(MotionEvent event) {
        Intrinsics.m151744j(event, "event");
        return this.spanHelper.m28866v(event) || super.dispatchHoverEvent(event);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        Intrinsics.m151744j(event, "event");
        return this.spanHelper.m28867w(event) || super.dispatchKeyEvent(event);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        super.onDraw(canvas);
        int i3 = 0;
        for (Object obj : this.accessibleImageSpans) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            this.spanHelper.m28852F(i3);
            i3 = i4;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean gainFocus, int direction, Rect previouslyFocusedRect) {
        super.onFocusChanged(gainFocus, direction, previouslyFocusedRect);
        this.spanHelper.m28855L(gainFocus, direction, previouslyFocusedRect);
    }

    @Override // android.view.View
    public void setContentDescription(@Nullable CharSequence contentDescription) {
        this._contentDescription = contentDescription != null ? contentDescription.toString() : null;
        super.setContentDescription(contentDescription);
    }

    @Override // com.yandex.div.internal.widget.EllipsizedTextView, android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        super.setText(text, type);
        m123767N();
    }
}

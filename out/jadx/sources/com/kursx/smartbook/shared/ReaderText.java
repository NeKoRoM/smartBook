package com.kursx.smartbook.shared;

import android.content.Context;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.app.NotificationCompat;
import com.json.C13832nb;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0014\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR$\u0010(\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R0\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\b\u0018\u00010)8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R*\u00108\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u0001018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00069"}, m150671d2 = {"Lcom/kursx/smartbook/shared/ReaderText;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "y", "()V", "", "selStart", "selEnd", "onSelectionChanged", "(II)V", "", "text", "Landroid/widget/TextView$BufferType;", "type", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "dispatchTouchEvent", "j", "I", "lastSelectionStart", CampaignEx.JSON_KEY_AD_K, "lastSelectionEnd", "Landroid/view/GestureDetector;", "l", "Landroid/view/GestureDetector;", "getGestureDetector", "()Landroid/view/GestureDetector;", "setGestureDetector", "(Landroid/view/GestureDetector;)V", "gestureDetector", "Lkotlin/Function1;", "", "m", "Lkotlin/jvm/functions/Function1;", "getOnSelectionChanged", "()Lkotlin/jvm/functions/Function1;", "setOnSelectionChanged", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", C13832nb.f102296q, "Lkotlin/jvm/functions/Function0;", "getOnEmptyAreaClick", "()Lkotlin/jvm/functions/Function0;", "setOnEmptyAreaClick", "(Lkotlin/jvm/functions/Function0;)V", "onEmptyAreaClick", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ReaderText extends AppCompatTextView {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int lastSelectionStart;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int lastSelectionEnd;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private GestureDetector gestureDetector;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private Function1 onSelectionChanged;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private Function0 onEmptyAreaClick;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReaderText(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(new ContextThemeWrapper(context, com.kursx.smartbook.res.R.style.f114269a), attrs);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(attrs, "attrs");
        m108415y();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.m151744j(event, "event");
        try {
            int selectionStart = getSelectionStart();
            int selectionEnd = getSelectionEnd();
            if (selectionStart < 0 || selectionEnd < 0) {
                CharSequence text = getText();
                Intrinsics.m151742h(text, "null cannot be cast to non-null type android.text.Spannable");
                Selection.setSelection((Spannable) text, getText().length());
            } else if (selectionStart != selectionEnd && event.getActionMasked() == 0) {
                setText(getText(), TextView.BufferType.SPANNABLE);
            }
            return super.dispatchTouchEvent(event);
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    @Nullable
    public final GestureDetector getGestureDetector() {
        return this.gestureDetector;
    }

    @Nullable
    public final Function0<Unit> getOnEmptyAreaClick() {
        return this.onEmptyAreaClick;
    }

    @Nullable
    public final Function1<String, Unit> getOnSelectionChanged() {
        return this.onSelectionChanged;
    }

    @Override // android.widget.TextView
    protected void onSelectionChanged(int selStart, int selEnd) {
        Function1 function1;
        super.onSelectionChanged(selStart, selEnd);
        if (selStart == selEnd || selStart < 0 || selEnd < 0) {
            return;
        }
        int iMin = Math.min(selStart, selEnd);
        int iMax = Math.max(selStart, selEnd);
        int i3 = this.lastSelectionStart;
        if ((i3 == iMin && this.lastSelectionEnd != iMax) || (i3 != iMin && this.lastSelectionEnd == iMax)) {
            String strSubstring = ViewExtensionsKt.m108775H(this).substring(iMin, iMax);
            Intrinsics.m151743i(strSubstring, "substring(...)");
            if (!StringsKt.m158041n0(strSubstring) && (function1 = this.onSelectionChanged) != null) {
                function1.invoke(strSubstring);
            }
        }
        this.lastSelectionStart = iMin;
        this.lastSelectionEnd = iMax;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.m151744j(event, "event");
        GestureDetector gestureDetector = this.gestureDetector;
        if (gestureDetector != null) {
            gestureDetector.onTouchEvent(event);
        }
        boolean z2 = event.getAction() == 1 && event.getEventTime() - event.getDownTime() < 200;
        Function0 function0 = this.onEmptyAreaClick;
        if (function0 != null && z2) {
            CharSequence text = getText();
            if (text instanceof Spannable) {
                float x2 = event.getX();
                int y2 = (int) event.getY();
                float scrollX = x2 + getScrollX();
                int scrollY = y2 + getScrollY();
                Layout layout = getLayout();
                int lineForVertical = layout.getLineForVertical(scrollY);
                float lineLeft = layout.getLineLeft(lineForVertical);
                if (scrollX > layout.getLineRight(lineForVertical) || scrollX < lineLeft) {
                    function0.invoke();
                    return super.onTouchEvent(event);
                }
                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, scrollX);
                ClickableSpan[] clickableSpanArr = (ClickableSpan[]) ((Spannable) text).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
                Intrinsics.m151741g(clickableSpanArr);
                if (clickableSpanArr.length == 0) {
                    function0.invoke();
                }
            }
        }
        return super.onTouchEvent(event);
    }

    public final void setGestureDetector(@Nullable GestureDetector gestureDetector) {
        this.gestureDetector = gestureDetector;
    }

    public final void setOnEmptyAreaClick(@Nullable Function0<Unit> function0) {
        this.onEmptyAreaClick = function0;
    }

    public final void setOnSelectionChanged(@Nullable Function1<? super String, Unit> function1) {
        this.onSelectionChanged = function1;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        try {
            super.setText(text, type);
        } catch (IndexOutOfBoundsException e3) {
            e3.printStackTrace();
        }
        this.lastSelectionStart = 0;
        this.lastSelectionEnd = 0;
    }

    /* JADX INFO: renamed from: y */
    public final void m108415y() {
        setTextIsSelectable(true);
        setBackgroundResource(android.R.color.transparent);
        setMovementMethod(LinkMovementMethod.getInstance());
    }
}

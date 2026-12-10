package com.kursx.smartbook.reader.tutors;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.kursx.smartbook.res.R;
import com.kursx.smartbook.shared.DisplayManager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJA\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ/\u0010\"\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\"\u0010#J7\u0010(\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u00162\u0006\u0010%\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0014¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b*\u0010+R\u0014\u0010\u001f\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010-R$\u00104\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00106\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00105R\u0014\u00108\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00105R\u0016\u0010 \u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010<\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u00105R\u0016\u0010>\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u00105R\u0016\u0010@\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u00105R\u0016\u0010B\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u00105R\u0014\u0010E\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010G\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010D¨\u0006H"}, m150671d2 = {"Lcom/kursx/smartbook/reader/tutors/TutorialLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "", "startX", "startY", "stopX", "stopY", "Landroid/graphics/Paint;", "paint", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/Canvas;FFFFLandroid/graphics/Paint;)V", "", "c", "()Z", "top", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Z)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "text", "isLast", "isNewTutors", "e", "(Landroid/view/View;Ljava/lang/CharSequence;ZZ)V", "changed", TtmlNode.LEFT, TtmlNode.RIGHT, "bottom", "onLayout", "(ZIIII)V", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "Lcom/kursx/smartbook/reader/tutors/TutorialListener;", "Lcom/kursx/smartbook/reader/tutors/TutorialListener;", "getListener", "()Lcom/kursx/smartbook/reader/tutors/TutorialListener;", "setListener", "(Lcom/kursx/smartbook/reader/tutors/TutorialListener;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "F", "spacing", "f", "lineWidth", "g", "Z", "h", "x", "i", "y", "j", "viewWidth", CampaignEx.JSON_KEY_AD_K, "viewHeight", "l", "Landroid/graphics/Paint;", "textPaint", "m", "backgroundPaint", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TutorialLayout extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TextView text;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private TutorialListener listener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final float spacing;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final float lineWidth;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean isLast;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private float x;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private float y;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private float viewWidth;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private float viewHeight;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Paint textPaint;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Paint backgroundPaint;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TutorialLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TutorialLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        DisplayManager displayManager = DisplayManager.f117298a;
        float fM108240b = displayManager.m108240b(16);
        this.spacing = fM108240b;
        float fM108240b2 = displayManager.m108240b(1);
        this.lineWidth = fM108240b2;
        setWillNotDraw(false);
        int color = ContextCompat.getColor(context, R.color.f114188M);
        int color2 = ContextCompat.getColor(context, R.color.f114180E);
        Paint paint = new Paint(1);
        paint.setColor(color);
        paint.setStrokeWidth(fM108240b2);
        this.textPaint = paint;
        Paint paint2 = new Paint();
        paint2.setColor(color2);
        this.backgroundPaint = paint2;
        setPadding((int) fM108240b, (int) fM108240b, (int) fM108240b, (int) fM108240b);
        TextView textView = new TextView(context);
        textView.setTextColor(color);
        textView.setGravity(17);
        textView.setTextSize(2, textView.getResources().getDimension(R.dimen.f114217c));
        this.text = textView;
        addView(textView);
    }

    public /* synthetic */ TutorialLayout(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    /* JADX INFO: renamed from: b */
    private final void m105897b(Canvas canvas, float startX, float startY, float stopX, float stopY, Paint paint) {
        float fAtan2 = (float) Math.atan2(stopY - startY, stopX - startX);
        Intrinsics.m151741g(paint);
        canvas.drawLine(startX, startY, stopX, stopY, paint);
        double d3 = stopX;
        double d4 = fAtan2;
        double d5 = d4 + 2.356194490192345d;
        double d6 = 20;
        double d7 = stopY;
        canvas.drawLine(stopX, stopY, (float) ((Math.cos(d5) * d6) + d3), (float) ((Math.sin(d5) * d6) + d7), paint);
        double d8 = d4 - 2.356194490192345d;
        canvas.drawLine(stopX, stopY, (float) (d3 + (Math.cos(d8) * d6)), (float) (d7 + (Math.sin(d8) * d6)), paint);
    }

    /* JADX INFO: renamed from: c */
    private final boolean m105898c() {
        float f3 = (this.viewHeight / 2) + this.y;
        int height = getHeight() / 2;
        return f3 < ((float) height) || height == 0;
    }

    /* JADX INFO: renamed from: d */
    private final void m105899d(boolean top) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = (top ? 48 : 80) | 17;
        int i3 = (int) (this.spacing * 3);
        int iM108240b = DisplayManager.f117298a.m108240b(64);
        if (top) {
            layoutParams.setMargins(0, i3, 0, 0);
        } else {
            layoutParams.setMargins(0, 0, 0, i3 + iM108240b);
        }
        this.text.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x005a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0060  */
    /* JADX INFO: renamed from: f */
    public static final boolean m105900f(boolean z2, TutorialLayout tutorialLayout, View view, View view2, MotionEvent motionEvent) {
        TutorialListener tutorialListener;
        TutorialListener tutorialListener2;
        if (z2) {
            float f3 = tutorialLayout.y;
            float f4 = tutorialLayout.viewHeight + f3;
            float y2 = motionEvent.getY();
            if (f3 <= y2 && y2 <= f4) {
                float f5 = tutorialLayout.x;
                float f6 = tutorialLayout.viewWidth + f5;
                float x2 = motionEvent.getX();
                if (f5 <= x2 && x2 <= f6) {
                    view.dispatchTouchEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), motionEvent.getX() - tutorialLayout.x, motionEvent.getY() - tutorialLayout.y, motionEvent.getMetaState()));
                    if (motionEvent.getAction() == 1 && (tutorialListener2 = tutorialLayout.listener) != null) {
                        tutorialListener2.onComplete();
                    }
                } else if (motionEvent.getAction() == 1) {
                    tutorialListener.mo105902a();
                }
            } else if (motionEvent.getAction() == 1 && (tutorialListener = tutorialLayout.listener) != null) {
                tutorialListener.mo105902a();
            }
        } else if (motionEvent.getAction() == 1) {
            tutorialListener.mo105902a();
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final void m105901e(final View view, CharSequence text, boolean isLast, final boolean isNewTutors) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(text, "text");
        this.isLast = isLast;
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        TextView textView = this.text;
        SpannableString spannableString = new SpannableString(text);
        if (StringsKt.m158007W(text, "\n", false, 2, null)) {
            spannableString.setSpan(new RelativeSizeSpan(0.5f), StringsKt.m158035k0(text, "\n", 0, false, 6, null) + 1, text.length(), 0);
        }
        textView.setText(spannableString);
        this.x = iArr[0];
        this.y = iArr[1];
        this.viewWidth = view.getWidth();
        this.viewHeight = view.getHeight();
        setOnTouchListener(new View.OnTouchListener() { // from class: com.kursx.smartbook.reader.tutors.a
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return TutorialLayout.m105900f(isNewTutors, this, view, view2, motionEvent);
            }
        });
        m105899d(!m105898c());
        invalidate();
    }

    @Nullable
    public final TutorialListener getListener() {
        return this.listener;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        super.onDraw(canvas);
        canvas.drawRect(0.0f, 0.0f, getWidth(), this.y, this.backgroundPaint);
        canvas.drawRect(0.0f, this.y + this.viewHeight, getWidth(), getHeight(), this.backgroundPaint);
        float f3 = this.y;
        canvas.drawRect(0.0f, f3, this.x, f3 + this.viewHeight, this.backgroundPaint);
        canvas.drawRect(this.x + this.viewWidth, this.y, getWidth(), this.y + this.viewHeight, this.backgroundPaint);
        boolean zM105898c = m105898c();
        float f4 = this.x + (this.viewWidth / 2);
        m105897b(canvas, f4, zM105898c ? this.text.getTop() - this.spacing : this.text.getBottom() + this.spacing, f4, this.y + (zM105898c ? this.viewHeight + this.spacing : -this.spacing), this.textPaint);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        m105899d(!m105898c());
    }

    public final void setListener(@Nullable TutorialListener tutorialListener) {
        this.listener = tutorialListener;
    }
}

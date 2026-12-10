package com.yandex.div.internal.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 n2\u00020\u0001:\u0001oB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ/\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001e\u001a\u0004\u0018\u00010\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J!\u0010$\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u00020#2\u0006\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\"\u001a\u00020\u0006H\u0003¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\fH\u0014¢\u0006\u0004\b'\u0010\u0018J\u000f\u0010(\u001a\u00020\fH\u0014¢\u0006\u0004\b(\u0010\u0018J\u000f\u0010)\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020\f2\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J1\u00109\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u00106\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u00062\u0006\u00108\u001a\u00020\u0006H\u0014¢\u0006\u0004\b9\u0010:J\u001f\u0010=\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u0006H\u0014¢\u0006\u0004\b=\u0010>J/\u0010?\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006H\u0014¢\u0006\u0004\b?\u0010\u0016J\u000f\u0010@\u001a\u00020\u0006H\u0004¢\u0006\u0004\b@\u0010AR*\u0010\u000b\u001a\u00020\n2\u0006\u0010B\u001a\u00020\n8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010*\"\u0004\bF\u0010\u000eR*\u0010L\u001a\u00020\u001b2\u0006\u0010B\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010\u001d\"\u0004\bJ\u0010KR\u0016\u0010N\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010HR4\u0010S\u001a\u0004\u0018\u00010\n2\b\u0010B\u001a\u0004\u0018\u00010\n8\u0006@BX\u0087\u000e¢\u0006\u0018\n\u0004\bO\u0010D\u0012\u0004\bR\u0010\u0018\u001a\u0004\bP\u0010*\"\u0004\bQ\u0010\u000eR.\u0010X\u001a\u0004\u0018\u00010\n2\b\u0010T\u001a\u0004\u0018\u00010\n8\u0006@BX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010D\u0012\u0004\bW\u0010\u0018\u001a\u0004\bV\u0010*R\"\u0010Z\u001a\u00020\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bY\u0010H\u001a\u0004\bZ\u0010\u001d\"\u0004\b[\u0010KR\u0016\u0010]\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010\u0017R\"\u0010a\u001a\u00020\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b^\u0010\u0017\u001a\u0004\b_\u0010A\"\u0004\b`\u00101R\u0018\u0010c\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010DR\u0016\u0010f\u001a\u00020d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010&R\u0016\u0010h\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010HR\u001a\u0010m\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bj\u0010k\u0012\u0004\bl\u0010\u0018¨\u0006p"}, m150671d2 = {"Lcom/yandex/div/internal/widget/EllipsizedTextView;", "Lcom/yandex/div/internal/widget/SuperLineHeightTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "ellipsis", "", "H", "(Ljava/lang/CharSequence;)V", "text", "setTextInternal", "width", "height", "oldWidth", "oldHeight", "J", "(IIII)V", "I", "()V", "C", "B", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Z", "A", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "z", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)I", "textWidth", "Landroid/text/Layout;", "D", "(Ljava/lang/CharSequence;I)Landroid/text/Layout;", "F", "onAttachedToWindow", "onDetachedFromWindow", "getText", "()Ljava/lang/CharSequence;", "Landroid/widget/TextView$BufferType;", "type", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "maxLines", "setMaxLines", "(I)V", "Landroid/text/TextUtils$TruncateAt;", "where", "setEllipsize", "(Landroid/text/TextUtils$TruncateAt;)V", "start", "lengthBefore", "lengthAfter", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "onSizeChanged", "y", "()I", "value", CampaignEx.JSON_KEY_AD_K, "Ljava/lang/CharSequence;", "getEllipsis", "setEllipsis", "l", "Z", "getAutoEllipsize", "setAutoEllipsize", "(Z)V", "autoEllipsize", "m", "isRemeasureNeeded", C13832nb.f102296q, "getEllipsizedText", "setEllipsizedText", "getEllipsizedText$annotations", "ellipsizedText", "<set-?>", "o", "getDisplayText", "getDisplayText$annotations", "displayText", TtmlNode.TAG_P, "isInternalTextChange", "setInternalTextChange", CampaignEx.JSON_KEY_AD_Q, "lastMeasuredWidth", "r", "getLastMeasuredHeight", "setLastMeasuredHeight", "lastMeasuredHeight", "s", "originalText", "", "t", "cachedEllipsisWidth", "u", "isEllipsizeRequested", "Lcom/yandex/div/internal/widget/AutoEllipsizeHelper;", "v", "Lcom/yandex/div/internal/widget/AutoEllipsizeHelper;", "getAutoEllipsizeHelper$annotations", "autoEllipsizeHelper", "w", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class EllipsizedTextView extends SuperLineHeightTextView {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private CharSequence ellipsis;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private boolean autoEllipsize;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean isRemeasureNeeded;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private CharSequence ellipsizedText;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private CharSequence displayText;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean isInternalTextChange;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private int lastMeasuredWidth;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private int lastMeasuredHeight;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private CharSequence originalText;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private float cachedEllipsisWidth;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private boolean isEllipsizeRequested;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final AutoEllipsizeHelper autoEllipsizeHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EllipsizedTextView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        CharSequence charSequence = "…";
        this.ellipsis = "…";
        this.lastMeasuredWidth = -1;
        this.lastMeasuredHeight = -1;
        this.cachedEllipsisWidth = -1.0f;
        this.autoEllipsizeHelper = new AutoEllipsizeHelper(this);
        if (isInEditMode()) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f131663m, i3, 0);
            Intrinsics.m151743i(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…extView, defStyleAttr, 0)");
            try {
                CharSequence text = typedArrayObtainStyledAttributes.getText(R.styleable.f131664n);
                if (text != null) {
                    charSequence = text;
                }
                setEllipsis(charSequence);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }
        m123727H(this.ellipsis);
    }

    public /* synthetic */ EllipsizedTextView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    /* JADX INFO: renamed from: A */
    private final CharSequence m123720A(CharSequence text) {
        CharSequence charSequence;
        int iM123730z;
        if (text == null || text.length() == 0 || (iM123730z = m123730z(text, (charSequence = this.ellipsis))) <= 0) {
            return null;
        }
        if (iM123730z == text.length()) {
            return text;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text, 0, iM123730z);
        spannableStringBuilder.append(charSequence);
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: B */
    private final void m123721B() {
        CharSequence charSequence = this.ellipsizedText;
        boolean z2 = m123726G() || Intrinsics.m151739e(this.ellipsis, "…");
        if (this.ellipsizedText != null || !z2) {
            if (z2) {
                CharSequence charSequence2 = this.originalText;
                if (charSequence2 != null) {
                    this.isRemeasureNeeded = !Intrinsics.m151739e(charSequence2, charSequence);
                } else {
                    charSequence2 = null;
                }
                setEllipsizedText(charSequence2);
            } else {
                setEllipsizedText(m123720A(this.originalText));
            }
        }
        this.isEllipsizeRequested = false;
    }

    /* JADX INFO: renamed from: C */
    private final void m123722C() {
        this.cachedEllipsisWidth = -1.0f;
        this.isRemeasureNeeded = false;
    }

    /* JADX INFO: renamed from: D */
    private final Layout m123723D(CharSequence text, int textWidth) {
        return new StaticLayout(text, getPaint(), textWidth, Layout.Alignment.ALIGN_NORMAL, getLineSpacingMultiplier(), getLineSpacingExtra(), true);
    }

    /* JADX INFO: renamed from: E */
    static /* synthetic */ Layout m123724E(EllipsizedTextView ellipsizedTextView, CharSequence charSequence, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layoutText");
        }
        if ((i4 & 2) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return ellipsizedTextView.m123723D(charSequence, i3);
    }

    /* JADX INFO: renamed from: F */
    private final Layout m123725F(CharSequence text, int textWidth) {
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(text, 0, text.length(), getPaint(), textWidth);
        Intrinsics.m151743i(builderObtain, "obtain(text, 0, text.length, paint, textWidth)");
        StaticLayout staticLayoutBuild = builderObtain.setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(getLineSpacingExtra(), getLineSpacingMultiplier()).setIncludePad(true).setHyphenationFrequency(getHyphenationFrequency()).build();
        Intrinsics.m151743i(staticLayoutBuild, "builder\n            .set…ncy)\n            .build()");
        return staticLayoutBuild;
    }

    /* JADX INFO: renamed from: G */
    private final boolean m123726G() {
        return getMaxLines() < 0 || getMaxLines() == Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: H */
    private final void m123727H(CharSequence ellipsis) {
        if (m123726G()) {
            super.setEllipsize(null);
        } else if (Intrinsics.m151739e(ellipsis, "…")) {
            super.setEllipsize(TextUtils.TruncateAt.END);
        } else {
            super.setEllipsize(null);
            m123728I();
            m123722C();
        }
        requestLayout();
    }

    /* JADX INFO: renamed from: I */
    private final void m123728I() {
        this.isEllipsizeRequested = true;
    }

    /* JADX INFO: renamed from: J */
    private final void m123729J(int width, int height, int oldWidth, int oldHeight) {
        if (width == oldWidth && height == oldHeight) {
            return;
        }
        m123728I();
    }

    private static /* synthetic */ void getAutoEllipsizeHelper$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getDisplayText$annotations() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getEllipsizedText$annotations() {
    }

    private final void setEllipsizedText(CharSequence charSequence) {
        this.ellipsizedText = charSequence;
        setTextInternal(charSequence);
    }

    private final void setTextInternal(CharSequence text) {
        this.isInternalTextChange = true;
        super.setText(text);
        this.isInternalTextChange = false;
    }

    /* JADX INFO: renamed from: z */
    private final int m123730z(CharSequence text, CharSequence ellipsis) {
        int iM123731y;
        if (text.length() == 0 || getMaxLines() == 0 || (iM123731y = m123731y()) <= 0) {
            return 0;
        }
        Layout layoutM123725F = TextViewsKt.m123774d(this) ? m123725F(text, iM123731y) : m123723D(text, iM123731y);
        int lineCount = layoutM123725F.getLineCount();
        float lineWidth = layoutM123725F.getLineWidth(lineCount - 1);
        if (lineCount < getMaxLines() || (lineCount == getMaxLines() && lineWidth <= iM123731y)) {
            this.isRemeasureNeeded = true;
            return text.length();
        }
        if (this.cachedEllipsisWidth == -1.0f) {
            this.cachedEllipsisWidth = m123724E(this, ellipsis, 0, 2, null).getLineWidth(0);
        }
        this.isRemeasureNeeded = true;
        float f3 = iM123731y - this.cachedEllipsisWidth;
        int offsetForHorizontal = layoutM123725F.getOffsetForHorizontal(getMaxLines() - 1, f3);
        while (layoutM123725F.getPrimaryHorizontal(offsetForHorizontal) > f3 && offsetForHorizontal > 0) {
            offsetForHorizontal--;
        }
        return (offsetForHorizontal <= 0 || !Character.isHighSurrogate(text.charAt(offsetForHorizontal + (-1)))) ? offsetForHorizontal : offsetForHorizontal - 1;
    }

    public final boolean getAutoEllipsize() {
        return this.autoEllipsize;
    }

    @Nullable
    public final CharSequence getDisplayText() {
        return this.displayText;
    }

    @NotNull
    public final CharSequence getEllipsis() {
        return this.ellipsis;
    }

    @Nullable
    public final CharSequence getEllipsizedText() {
        return this.ellipsizedText;
    }

    protected final int getLastMeasuredHeight() {
        return this.lastMeasuredHeight;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    @NotNull
    public CharSequence getText() {
        CharSequence charSequence = this.originalText;
        return charSequence == null ? "" : charSequence;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.autoEllipsizeHelper.m123689d();
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.autoEllipsizeHelper.m123690e();
    }

    @Override // com.yandex.div.internal.widget.SuperLineHeightTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        m123729J(getMeasuredWidth(), getMeasuredHeight(), this.lastMeasuredWidth, this.lastMeasuredHeight);
        if (this.isEllipsizeRequested) {
            m123721B();
            CharSequence charSequence = this.ellipsizedText;
            if (charSequence != null) {
                if (!this.isRemeasureNeeded) {
                    charSequence = null;
                }
                if (charSequence != null) {
                    super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                }
            }
        }
        this.lastMeasuredWidth = getMeasuredWidth();
    }

    @Override // android.view.View
    protected void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
        super.onSizeChanged(width, height, oldWidth, oldHeight);
        m123729J(width, height, oldWidth, oldHeight);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    protected void onTextChanged(CharSequence text, int start, int lengthBefore, int lengthAfter) {
        super.onTextChanged(text, start, lengthBefore, lengthAfter);
        if (this.isInternalTextChange) {
            return;
        }
        this.originalText = text;
        requestLayout();
        m123728I();
    }

    public final void setAutoEllipsize(boolean z2) {
        this.autoEllipsize = z2;
        this.autoEllipsizeHelper.m123691g(z2);
    }

    public final void setEllipsis(@NotNull CharSequence value) {
        Intrinsics.m151744j(value, "value");
        m123727H(value);
        this.ellipsis = value;
    }

    @Override // android.widget.TextView
    public void setEllipsize(@Nullable TextUtils.TruncateAt where) {
    }

    protected final void setInternalTextChange(boolean z2) {
        this.isInternalTextChange = z2;
    }

    protected final void setLastMeasuredHeight(int i3) {
        this.lastMeasuredHeight = i3;
    }

    @Override // android.widget.TextView
    public void setMaxLines(int maxLines) {
        if (maxLines == getMaxLines()) {
            return;
        }
        super.setMaxLines(maxLines);
        m123727H(this.ellipsis);
        m123728I();
        m123722C();
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        this.displayText = text;
        super.setText(text, type);
    }

    /* JADX INFO: renamed from: y */
    protected final int m123731y() {
        return (getMeasuredWidth() - getCompoundPaddingLeft()) - getCompoundPaddingRight();
    }
}

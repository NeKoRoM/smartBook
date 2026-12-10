package ru.yoomoney.sdk.gui.utils.properties;

import android.widget.TextView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u00022\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ.\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00022\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lru/yoomoney/sdk/gui/utils/properties/TextValueProperty;", "Lkotlin/properties/ReadWriteProperty;", "", "", "Lkotlin/Function0;", "Landroid/widget/TextView;", "textView", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "thisRef", "Lkotlin/reflect/KProperty;", "property", "a", "(Ljava/lang/Object;Lkotlin/reflect/KProperty;)Ljava/lang/CharSequence;", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;Lkotlin/reflect/KProperty;Ljava/lang/CharSequence;)V", "Lkotlin/jvm/functions/Function0;", "getTextView", "()Lkotlin/jvm/functions/Function0;", "Ljava/lang/CharSequence;", "field", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class TextValueProperty implements ReadWriteProperty<Object, CharSequence> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function0 textView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private CharSequence field;

    public TextValueProperty(Function0 textView) {
        Intrinsics.m151744j(textView, "textView");
        this.textView = textView;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public CharSequence getValue(Object thisRef, KProperty property) {
        Intrinsics.m151744j(thisRef, "thisRef");
        Intrinsics.m151744j(property, "property");
        return this.field;
    }

    @Override // kotlin.properties.ReadWriteProperty
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void setValue(Object thisRef, KProperty property, CharSequence value) {
        Unit unit;
        Intrinsics.m151744j(thisRef, "thisRef");
        Intrinsics.m151744j(property, "property");
        this.field = value;
        TextView textView = (TextView) this.textView.invoke();
        if (value != null) {
            ViewExtensions.m166279i(textView);
            textView.setText(value);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            ViewExtensions.m166275e(textView);
        }
    }
}

package com.yandex.div.core.expression.storedvalues;

import android.net.Uri;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.DivViewFacade;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.data.StoredValue;
import com.yandex.div.evaluable.types.Color;
import com.yandex.div.evaluable.types.Url;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.parser.ParsingConvertersKt;
import com.yandex.div.internal.util.ConvertUtilsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u0004*\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u0006*\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\bJ\u0013\u0010!\u001a\u00020 *\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J\u001c\u0010$\u001a\u00020#*\u00020\u0004H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b$\u0010%J\u001c\u0010'\u001a\u00020&*\u00020\u0004H\u0002ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b'\u0010\u001e\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006("}, m150671d2 = {"Lcom/yandex/div/core/expression/storedvalues/StoredValuesActionHandler;", "", "<init>", "()V", "", "authority", "", "a", "(Ljava/lang/String;)Z", "Landroid/net/Uri;", "uri", "Lcom/yandex/div/core/DivViewFacade;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/net/Uri;Lcom/yandex/div/core/DivViewFacade;)Z", "forName", "c", "(Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/String;", "Lcom/yandex/div/data/StoredValue$Type;", "type", "name", "value", "Lcom/yandex/div/data/StoredValue;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/yandex/div/data/StoredValue$Type;Ljava/lang/String;Ljava/lang/String;)Lcom/yandex/div/data/StoredValue;", "", "i", "(Ljava/lang/String;)J", "", "h", "(Ljava/lang/String;)I", "e", "", "g", "(Ljava/lang/String;)D", "Lcom/yandex/div/evaluable/types/Url;", "j", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/yandex/div/evaluable/types/Color;", "f", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class StoredValuesActionHandler {

    /* JADX INFO: renamed from: a */
    public static final StoredValuesActionHandler f132055a = new StoredValuesActionHandler();

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f132056a;

        static {
            int[] iArr = new int[StoredValue.Type.values().length];
            try {
                iArr[StoredValue.Type.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StoredValue.Type.INTEGER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StoredValue.Type.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StoredValue.Type.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StoredValue.Type.COLOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StoredValue.Type.URL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f132056a = iArr;
        }
    }

    private StoredValuesActionHandler() {
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m120413a(String authority) {
        return Intrinsics.m151739e(authority, "set_stored_value");
    }

    /* JADX INFO: renamed from: b */
    private final StoredValue m120414b(StoredValue.Type type, String name, String value) {
        switch (WhenMappings.f132056a[type.ordinal()]) {
            case 1:
                return new StoredValue.StringStoredValue(name, value);
            case 2:
                return new StoredValue.IntegerStoredValue(name, m120421i(value));
            case 3:
                return new StoredValue.BooleanStoredValue(name, m120417e(value));
            case 4:
                return new StoredValue.DoubleStoredValue(name, m120419g(value));
            case 5:
                return new StoredValue.ColorStoredValue(name, m120418f(value), null);
            case 6:
                return new StoredValue.UrlStoredValue(name, m120422j(value), null);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: c */
    private final String m120415c(Uri uri, String str) {
        String queryParameter = uri.getQueryParameter(str);
        if (queryParameter != null) {
            return queryParameter;
        }
        KAssert kAssert = KAssert.f135472a;
        if (Assert.m123228q()) {
            Assert.m123222k("The required parameter " + str + " is missing");
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m120416d(Uri uri, DivViewFacade view) {
        String strM120415c;
        String strM120415c2;
        Long lP;
        StoredValue.Type typeM122810a;
        Intrinsics.m151744j(uri, "uri");
        Intrinsics.m151744j(view, "view");
        Div2View div2View = view instanceof Div2View ? (Div2View) view : null;
        if (div2View == null) {
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("Handler view is not instance of Div2View");
            }
            return false;
        }
        StoredValuesActionHandler storedValuesActionHandler = f132055a;
        String strM120415c3 = storedValuesActionHandler.m120415c(uri, "name");
        if (strM120415c3 == null || (strM120415c = storedValuesActionHandler.m120415c(uri, "value")) == null || (strM120415c2 = storedValuesActionHandler.m120415c(uri, "lifetime")) == null || (lP = StringsKt.m157952p(strM120415c2)) == null) {
            return false;
        }
        long jLongValue = lP.longValue();
        String strM120415c4 = storedValuesActionHandler.m120415c(uri, "type");
        if (strM120415c4 == null || (typeM122810a = StoredValue.Type.INSTANCE.m122810a(strM120415c4)) == null) {
            return false;
        }
        try {
            StoredValue storedValueM120414b = storedValuesActionHandler.m120414b(typeM122810a, strM120415c3, strM120415c);
            StoredValuesController storedValuesControllerMo120178k = div2View.getDiv2Component().mo120178k();
            Intrinsics.m151743i(storedValuesControllerMo120178k, "div2View.div2Component.storedValuesController");
            return storedValuesControllerMo120178k.m120431g(storedValueM120414b, jLongValue, div2View.getViewComponent().mo120206a().m122383a(div2View.getDivTag(), div2View.getDivData()));
        } catch (StoredValueDeclarationException e3) {
            KAssert kAssert2 = KAssert.f135472a;
            if (!Assert.m123228q()) {
                return false;
            }
            Assert.m123222k("Stored value '" + strM120415c3 + "' declaration failed: " + e3.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    private final boolean m120417e(String str) {
        try {
            Boolean boolN1 = StringsKt.m158042n1(str);
            return boolN1 != null ? boolN1.booleanValue() : ConvertUtilsKt.m123530b(m120420h(str));
        } catch (IllegalArgumentException e3) {
            throw new StoredValueDeclarationException(null, e3, 1, null);
        }
    }

    /* JADX INFO: renamed from: f */
    private final int m120418f(String str) {
        Integer num = (Integer) ParsingConvertersKt.m123467e().invoke(str);
        if (num != null) {
            return Color.m123106d(num.intValue());
        }
        throw new StoredValueDeclarationException("Wrong value format for color stored value: '" + str + '\'', null, 2, null);
    }

    /* JADX INFO: renamed from: g */
    private final double m120419g(String str) {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException e3) {
            throw new StoredValueDeclarationException(null, e3, 1, null);
        }
    }

    /* JADX INFO: renamed from: h */
    private final int m120420h(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e3) {
            throw new StoredValueDeclarationException(null, e3, 1, null);
        }
    }

    /* JADX INFO: renamed from: i */
    private final long m120421i(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e3) {
            throw new StoredValueDeclarationException(null, e3, 1, null);
        }
    }

    /* JADX INFO: renamed from: j */
    private final String m120422j(String str) {
        try {
            return Url.INSTANCE.m123131a(str);
        } catch (IllegalArgumentException e3) {
            throw new StoredValueDeclarationException(null, e3, 1, null);
        }
    }
}

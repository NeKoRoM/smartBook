package com.kursx.smartbook.shared;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.SpinnerAdapter;
import com.json.C12918ad;
import com.json.C14170v8;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.DropDown;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001#B9\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ7\u0010\u0016\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR%\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$"}, m150671d2 = {"Lcom/kursx/smartbook/shared/LanguageSpinnerAdapter;", "Landroid/widget/ArrayAdapter;", "", "Landroid/widget/AdapterView$OnItemSelectedListener;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "", "itemLayout", "Lkotlin/Function1;", "", "callback", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/shared/LanguageStorage;ILkotlin/jvm/functions/Function1;)V", "Landroid/widget/AdapterView;", "parent", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, C14170v8.h.f104147L, "", "id", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "onNothingSelected", "(Landroid/widget/AdapterView;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/shared/LanguageStorage;", "getLanguageStorage", "()Lcom/kursx/smartbook/shared/LanguageStorage;", "c", "Lkotlin/jvm/functions/Function1;", "getCallback", "()Lkotlin/jvm/functions/Function1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class LanguageSpinnerAdapter extends ArrayAdapter<String> implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final LanguageStorage languageStorage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function1 callback;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JQ\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J[\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u00172\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/shared/LanguageSpinnerAdapter$Companion;", "", "<init>", "()V", "Lcom/kursx/smartbook/shared/view/DropDown;", "dropDown", "", C12918ad.f95477p, "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "", "itemLayout", "Lkotlin/Function1;", "", "callback", "i", "(Lcom/kursx/smartbook/shared/view/DropDown;Ljava/lang/String;Lcom/kursx/smartbook/shared/LanguageStorage;ILkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "l", "(Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/view/DropDown;Ljava/lang/String;Lcom/kursx/smartbook/shared/LanguageStorage;ILkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", "resetTranslators", "new", "r", "(Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/view/DropDown;Lcom/kursx/smartbook/shared/LanguageStorage;ZZLkotlin/jvm/functions/Function1;)V", "w", "()Ljava/lang/String;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: i */
        private final void m108318i(final DropDown dropDown, final String lang, final LanguageStorage languageStorage, int itemLayout, Function1 callback) {
            Context context = dropDown.getSpinner().getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            LanguageSpinnerAdapter languageSpinnerAdapter = new LanguageSpinnerAdapter(context, languageStorage, itemLayout, callback);
            dropDown.getSpinner().setAdapter((SpinnerAdapter) languageSpinnerAdapter);
            dropDown.getSpinner().setOnItemSelectedListener(languageSpinnerAdapter);
            dropDown.getSpinner().setSelection(languageStorage.m108347l(lang));
            dropDown.getSpinner().post(new Runnable() { // from class: com.kursx.smartbook.shared.v
                @Override // java.lang.Runnable
                public final void run() {
                    LanguageSpinnerAdapter.Companion.m108320k(dropDown, languageStorage, lang);
                }
            });
        }

        /* JADX INFO: renamed from: j */
        static /* synthetic */ void m108319j(Companion companion, DropDown dropDown, String str, LanguageStorage languageStorage, int i3, Function1 function1, int i4, Object obj) {
            if ((i4 & 8) != 0) {
                i3 = R.layout.f117454m;
            }
            int i5 = i3;
            if ((i4 & 16) != 0) {
                function1 = null;
            }
            companion.m108318i(dropDown, str, languageStorage, i5, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static final void m108320k(DropDown dropDown, LanguageStorage languageStorage, String str) {
            dropDown.getSpinner().setSelection(languageStorage.m108347l(str));
        }

        /* JADX INFO: renamed from: m */
        public static /* synthetic */ void m108321m(Companion companion, Router router, DropDown dropDown, String str, LanguageStorage languageStorage, int i3, Function1 function1, int i4, Object obj) {
            if ((i4 & 16) != 0) {
                i3 = R.layout.f117454m;
            }
            int i5 = i3;
            if ((i4 & 32) != 0) {
                function1 = new Function1() { // from class: com.kursx.smartbook.shared.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LanguageSpinnerAdapter.Companion.m108322n((String) obj2);
                    }
                };
            }
            companion.m108330l(router, dropDown, str, languageStorage, i5, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public static final Unit m108322n(String it) {
            Intrinsics.m151744j(it, "it");
            return Unit.f175455a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public static final Unit m108323o(DropDown dropDown, LanguageStorage languageStorage, Function1 function1, String language) {
            Intrinsics.m151744j(language, "language");
            dropDown.getSpinner().setSelection(languageStorage.m108347l(language));
            function1.invoke(language);
            return Unit.f175455a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static final void m108324p(Router router, Function1 function1, View view) {
            router.mo104097b(false, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static final boolean m108325q(Router router, Function1 function1, View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                router.mo104097b(false, function1);
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t */
        public static final Unit m108327t(Preferences preferences, DropDown dropDown, LanguageStorage languageStorage, boolean z2, Function1 function1, String language) {
            Intrinsics.m151744j(language, "language");
            if (Intrinsics.m151739e(language, preferences.m104959v())) {
                return Unit.f175455a;
            }
            preferences.m104931C(SBKey.TO_LANGUAGE_NAME.f112726c, language);
            dropDown.setSelection(languageStorage.m108347l(language));
            if (z2) {
                preferences.m104941b(SBKey.SETTINGS_AUTO_TRANSLATE.f112674c);
            }
            if (function1 != null) {
                function1.invoke(language);
            }
            return Unit.f175455a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public static final void m108328u(Router router, boolean z2, Function1 function1, View view) {
            router.mo104097b(z2, function1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: v */
        public static final boolean m108329v(Router router, boolean z2, Function1 function1, View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                router.mo104097b(z2, function1);
            }
            return true;
        }

        /* JADX INFO: renamed from: l */
        public final void m108330l(final Router router, final DropDown dropDown, String lang, final LanguageStorage languageStorage, int itemLayout, final Function1 callback) {
            Intrinsics.m151744j(router, "router");
            Intrinsics.m151744j(dropDown, "dropDown");
            Intrinsics.m151744j(languageStorage, "languageStorage");
            Intrinsics.m151744j(callback, "callback");
            final Function1 function1 = new Function1() { // from class: com.kursx.smartbook.shared.w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LanguageSpinnerAdapter.Companion.m108323o(dropDown, languageStorage, callback, (String) obj);
                }
            };
            m108318i(dropDown, lang, languageStorage, itemLayout, function1);
            dropDown.getIndicator().setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.shared.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LanguageSpinnerAdapter.Companion.m108324p(router, function1, view);
                }
            });
            dropDown.getSpinner().setOnTouchListener(new View.OnTouchListener() { // from class: com.kursx.smartbook.shared.y
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return LanguageSpinnerAdapter.Companion.m108325q(router, function1, view, motionEvent);
                }
            });
        }

        /* JADX INFO: renamed from: r */
        public final void m108331r(final Router router, final Preferences prefs, final DropDown dropDown, final LanguageStorage languageStorage, final boolean resetTranslators, final boolean z2, final Function1 callback) {
            Intrinsics.m151744j(router, "router");
            Intrinsics.m151744j(prefs, "prefs");
            Intrinsics.m151744j(dropDown, "dropDown");
            Intrinsics.m151744j(languageStorage, "languageStorage");
            final Function1 function1 = new Function1() { // from class: com.kursx.smartbook.shared.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LanguageSpinnerAdapter.Companion.m108327t(prefs, dropDown, languageStorage, resetTranslators, callback, (String) obj);
                }
            };
            m108319j(this, dropDown, prefs.m104959v(), languageStorage, 0, function1, 8, null);
            dropDown.getIndicator().setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.shared.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LanguageSpinnerAdapter.Companion.m108328u(router, z2, function1, view);
                }
            });
            dropDown.getSpinner().setOnTouchListener(new View.OnTouchListener() { // from class: com.kursx.smartbook.shared.t
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return LanguageSpinnerAdapter.Companion.m108329v(router, z2, function1, view, motionEvent);
                }
            });
        }

        /* JADX INFO: renamed from: w */
        public final String m108332w() {
            return EncrDataImpl.INSTANCE.m108271a(io.appmetrica.analytics.BuildConfig.API_LEVEL);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguageSpinnerAdapter(Context context, LanguageStorage languageStorage, int i3, Function1 function1) {
        super(context, i3, languageStorage.getValues());
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        this.languageStorage = languageStorage;
        this.callback = function1;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView parent, View view, int position, long id) {
        Function1 function1 = this.callback;
        if (function1 != null) {
            Object obj = this.languageStorage.getKeys().get(position);
            Intrinsics.m151743i(obj, "get(...)");
            function1.invoke(obj);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView parent) {
    }
}

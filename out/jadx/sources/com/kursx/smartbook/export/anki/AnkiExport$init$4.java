package com.kursx.smartbook.export.anki;

import android.content.Context;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Toast;
import com.json.C14170v8;
import com.kursx.smartbook.export.databinding.FragmentExportBinding;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.interfaces.OnItemSelectedListener;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, m150671d2 = {"com/kursx/smartbook/export/anki/AnkiExport$init$4", "Lcom/kursx/smartbook/shared/interfaces/OnItemSelectedListener;", "onItemSelected", "", "parent", "Landroid/widget/AdapterView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/view/View;", C14170v8.h.f104147L, "", "id", "", "export_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class AnkiExport$init$4 extends OnItemSelectedListener {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ AnkiExport f109261b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Context f109262c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ FragmentExportBinding f109263d;

    AnkiExport$init$4(AnkiExport ankiExport, Context context, FragmentExportBinding fragmentExportBinding) {
        this.f109261b = ankiExport;
        this.f109262c = context;
        this.f109263d = fragmentExportBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Unit m102700b(Context context, FragmentExportBinding fragmentExportBinding, String error) {
        Intrinsics.m151744j(error, "error");
        Toast.makeText(context, error, 0).show();
        fragmentExportBinding.f109291k.getSpinner().setSelection(0);
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.shared.interfaces.OnItemSelectedListener, android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView parent, View view, int position, long id) {
        Intrinsics.m151744j(parent, "parent");
        DeckType deckType = (DeckType) DeckType.INSTANCE.m102715a().get(position);
        AnkiApi ankiApiM102696a = this.f109261b.getAnkiApi();
        final Context context = this.f109262c;
        final FragmentExportBinding fragmentExportBinding = this.f109263d;
        ankiApiM102696a.m102673f(deckType, new Function1() { // from class: com.kursx.smartbook.export.anki.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AnkiExport$init$4.m102700b(context, fragmentExportBinding, (String) obj);
            }
        });
        this.f109261b.getPrefs().m104931C(SBKey.ANKI_MODEL_NAME.f112570c, deckType.getName());
    }
}

package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.p346my.target.common.models.AudioData;
import com.p346my.target.common.models.ShareButtonData;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.d0 */
/* JADX INFO: loaded from: classes2.dex */
public class C17752d0 extends AbstractC17717b1 {
    public C17752d0(C18018s c18018s, C17853j c17853j, Context context) {
        super(c18018s, c17853j, 1, context);
    }

    /* JADX INFO: renamed from: a */
    public static C17752d0 m116642a(C18018s c18018s, C17853j c17853j, Context context) {
        return new C17752d0(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public final void m116643a(JSONObject jSONObject, C17757d5 c17757d5) {
        m116480a(jSONObject, (AbstractC17786f0) c17757d5);
        Boolean boolM117842h = this.f127872a.m117842h();
        c17757d5.setAllowSeek(boolM117842h != null ? boolM117842h.booleanValue() : jSONObject.optBoolean("allowSeek", c17757d5.isAllowSeek()));
        Boolean boolM117844i = this.f127872a.m117844i();
        c17757d5.setAllowSkip(boolM117844i != null ? boolM117844i.booleanValue() : jSONObject.optBoolean("allowSkip", c17757d5.isAllowSkip()));
        Boolean boolM117846j = this.f127872a.m117846j();
        c17757d5.setAllowTrackChange(boolM117846j != null ? boolM117846j.booleanValue() : jSONObject.optBoolean("allowTrackChange", c17757d5.isAllowTrackChange()));
    }

    /* JADX INFO: renamed from: b */
    public boolean m116644b(JSONObject jSONObject, C17757d5 c17757d5) {
        if (m116483d(jSONObject, c17757d5)) {
            return true;
        }
        float fOptDouble = (float) jSONObject.optDouble(IronSourceConstants.EVENTS_DURATION, 0.0d);
        if (fOptDouble <= 0.0f) {
            m116479a("Required field", "unable to set duration " + fOptDouble, c17757d5.getId());
            return false;
        }
        c17757d5.setAutoPlay(jSONObject.optBoolean("autoplay", c17757d5.isAutoPlay()));
        c17757d5.setHasCtaButton(jSONObject.optBoolean("hasCtaButton", c17757d5.isHasCtaButton()));
        c17757d5.setAdText(jSONObject.optString("adText", c17757d5.getAdText()));
        m116643a(jSONObject, c17757d5);
        m116482c(jSONObject, (AbstractC17786f0) c17757d5);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("shareButtons");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    ShareButtonData shareButtonDataNewData = ShareButtonData.newData();
                    shareButtonDataNewData.setName(jSONObjectOptJSONObject.optString("name"));
                    shareButtonDataNewData.setUrl(jSONObjectOptJSONObject.optString("url"));
                    shareButtonDataNewData.setImageUrl(jSONObjectOptJSONObject.optString("imageUrl"));
                    c17757d5.addShareButtonData(shareButtonDataNewData);
                }
            }
        }
        return m116645c(jSONObject, c17757d5);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m116645c(JSONObject jSONObject, C17757d5 c17757d5) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("mediafiles");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            AbstractC17864ja.m117087a("AudioBannerParser: Mediafiles array is empty");
            return false;
        }
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("src");
                if (!TextUtils.isEmpty(strOptString)) {
                    AudioData audioDataNewAudioData = AudioData.newAudioData(strOptString);
                    audioDataNewAudioData.setBitrate(jSONObjectOptJSONObject.optInt("bitrate"));
                    c17757d5.setMediaData(audioDataNewAudioData);
                    return true;
                }
                m116479a("Bad value", "bad mediafile object, src = " + strOptString, c17757d5.getId());
            }
        }
        return false;
    }
}

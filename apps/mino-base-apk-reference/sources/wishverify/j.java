package wishverify;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.dtf.face.log.RecordService;
import com.dtf.face.ui.toyger.IWishPresenter;
import com.dtf.voice.api.IVoiceCallBack;
import com.dtf.voice.api.VoiceFacade;
import com.dtf.voice.api.VoiceResponse;

/* loaded from: classes3.dex */
public class j {
    public VoiceFacade a;
    public q b;
    public z e;
    public Activity f;
    public IVoiceCallBack g;
    public boolean h;
    public p i;
    public IWishPresenter.IWishControlCallback l;
    public b c = new b(this, null);
    public boolean d = false;
    public int j = 0;
    public int k = 0;

    public class a implements p {
        public final /* synthetic */ z a;
        public final /* synthetic */ Activity b;
        public final /* synthetic */ IVoiceCallBack c;

        public a(z zVar, Activity activity, IVoiceCallBack iVoiceCallBack) {
            this.a = zVar;
            this.b = activity;
            this.c = iVoiceCallBack;
        }

        public void a(VoiceResponse voiceResponse) {
            RecordService.getInstance().recordEvent(2, "wishEvidence", "type", "voiceResponse", "response", voiceResponse.toString());
            IVoiceCallBack iVoiceCallBack = this.c;
            if (iVoiceCallBack != null) {
                iVoiceCallBack.onVoiceResponse(voiceResponse);
            }
        }
    }

    public class b implements ServiceConnection {
        public b() {
        }

        public /* synthetic */ b(j jVar, a aVar) {
            this();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            j jVar = j.this;
            q qVar = (q) iBinder;
            jVar.b = qVar;
            qVar.a((Intent) null, jVar.i);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            j.this.b = null;
        }
    }

    public j(Activity activity, z zVar, IVoiceCallBack iVoiceCallBack, boolean z) {
        this.f = activity;
        this.e = zVar;
        this.g = iVoiceCallBack;
        this.h = z;
        if (z) {
            this.i = new a(zVar, activity, iVoiceCallBack);
        }
    }
}

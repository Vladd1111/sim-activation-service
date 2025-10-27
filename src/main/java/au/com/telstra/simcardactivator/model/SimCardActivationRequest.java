package au.com.telstra.simcardactivator.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SimCardActivationRequest {
        private String iccid;
        private String customerEmail;
}

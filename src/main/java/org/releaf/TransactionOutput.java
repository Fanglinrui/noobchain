package org.releaf;

import java.security.PublicKey;

/**
 * TransactionOutput将显示交易中发送给各方的最终金额。当这些数字作为新交易的inputs时，它们将成为你有比特币能发送的证明。
 */
public class TransactionOutput {
    public String id;
    public PublicKey recipient; // also known as the new owner of these coins;
    public float value; // the amount of coins they own
    public String parentTransactionId; // the id of the trx this output was created in

    // Constructor
    public TransactionOutput(PublicKey recipient, float value, String parentTransactionId) {
        this.recipient = recipient;
        this.value = value;
        this.parentTransactionId = parentTransactionId;
        this.id = StringUtil.applySha256(StringUtil.getStringFromKey(recipient) +
                                                                            Float.toString(value) +
                                                                            parentTransactionId);
    }

    // Check if coin belongs to you
    public boolean isMine(PublicKey publicKey) {
        return (publicKey == recipient);
    }
}

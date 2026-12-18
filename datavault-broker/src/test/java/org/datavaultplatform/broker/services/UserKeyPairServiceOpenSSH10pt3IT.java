package org.datavaultplatform.broker.services;

import lombok.extern.slf4j.Slf4j;
import org.datavaultplatform.common.docker.DockerImage;
import org.testcontainers.utility.DockerImageName;

/**
 * This test that we CAN use a generated KeyPair to make an SSH/SFTP connection
 * to a server running OpenSSH 10.3
 */
@Slf4j
public class UserKeyPairServiceOpenSSH10pt3IT extends BaseUserKeyPairServiceOpenSSHTest {


    @Override
    public DockerImageName getDockerImageForOpenSSH() {
        return DockerImageName.parse(DockerImage.OPEN_SSH_10pt3_IMAGE_NAME);
    }

    @Override
    public boolean isSuccessExpected() {
        return true;
    }

}
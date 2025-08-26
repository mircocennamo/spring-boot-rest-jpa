java  -XX:+UseZGC -XX:+ZGenerational -Xms1g -Xmx1g -XX:+ExitOnOutOfMemoryError \
-javaagent:./elastic-apm-agent-1.52.0.jar \
-Delastic.apm.service_name=service_name_spring_boot_rest_jpa \
-Delastic.apm.server_url=http://192.168.1.102:8200 \
-Delastic.apm.environment=test \
-Delastic.apm.application_packages=com.avanade \
-Delastic.apm.capture_body=all \
-Delastic.apm.capture_headers=true \
-Delastic.apm.allow_non_exemplary_http_headers=true \
-Delastic.apm.transaction_max_spans=500 \
-jar ../target/rest-jpa-0.0.1-SNAPSHOT.jar \
--logging.config=./logback-spring.xml 2>&1
echo $! > ./pid.file
#!/usr/bin/env sh

set -e
terraform init

set +e
terraform plan -detailed-exitcode
PLAN_RESULT="$?"
set -e

if [ "${PLAN_RESULT}" = "2" ]
then
  terraform apply
else
  exit ${PLAN_RESULT}
fi

<?php
require __DIR__ . '/db.php';

$method = $_SERVER['REQUEST_METHOD'];

if ($method === 'GET') {
  $st = $pdo->query("SELECT * FROM categorias ORDER BY nome");
  echo json_encode($st->fetchAll());
  exit;
}

if ($method === 'POST') {
  $d = body_json();
  if (empty($d['nome'])) { http_response_code(400); echo json_encode(['error'=>'nome obrigatório']); exit; }
  $st = $pdo->prepare("INSERT INTO categorias (nome) VALUES (:nome)");
  $st->execute(['nome' => $d['nome']]);
  echo json_encode(['id' => intval($pdo->lastInsertId())]);
  exit;
}

if ($method === 'DELETE') {
  $id = intval($_GET['id'] ?? 0);
  if ($id <= 0) { http_response_code(400); echo json_encode(['error'=>'id obrigatório']); exit; }
  $st = $pdo->prepare("DELETE FROM categorias WHERE id=:id");
  $st->execute(['id'=>$id]);
  echo json_encode(['ok'=>true]);
  exit;
}

http_response_code(405);
echo json_encode(['error' => 'Método não suportado']);
